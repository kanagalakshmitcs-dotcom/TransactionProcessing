package com.example.transaction.service;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.example.transaction.model.TransactionDto;
import com.example.transaction.repository.AccountRepository;
import com.example.transaction.repository.TransactionRepository;

import ch.qos.logback.classic.Logger;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;

@Service
public class TransactionCSVProcessor {

	private final Validator validator;
	
	@Autowired
	private TransactionRepository txnRepository;
	
	@Autowired 
	private AccountRepository accRepo;

	private Logger LOGGER = (Logger) LoggerFactory.getLogger(TransactionCSVProcessor.class);

	public TransactionCSVProcessor() {
		ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
		this.validator = factory.getValidator();
	}

	public List<TransactionDto> readAndValidateCsv(String filePath) throws IOException {
		List<TransactionDto> validTransactions = new ArrayList<>();

		CSVFormat format = CSVFormat.Builder.create()
				.setHeader()
				.setSkipHeaderRecord(true)
				.setIgnoreHeaderCase(true)
				.setTrim(true)
				.build();


		try (Reader reader = new FileReader(filePath);
				CSVParser parser = new CSVParser(reader, format)){

			for (CSVRecord record : parser) {
				TransactionDto dto = new TransactionDto();
				dto.setAccountId(record.get("accountId"));
				dto.setAmount(Double.parseDouble(record.get("amount")));
				dto.setTxnType(record.get("txnType"));

				Set<ConstraintViolation<TransactionDto>> violations = validator.validate(dto);
				if (violations.isEmpty()) {
					validTransactions.add(dto);
				} else {
					LOGGER.info("❌ Invalid record: " + record);
					for (ConstraintViolation<TransactionDto> violation : violations) {
						LOGGER.info("   → " + violation.getPropertyPath() + ": " + violation.getMessage());
					}
				}
			}
		}

		return validTransactions;
	}

	public List<TransactionDto> processBulkTransactions(MultipartFile file )
	{
		List<TransactionDto> Transactions = new ArrayList<>();

		CSVFormat format = CSVFormat.Builder.create()
				.setHeader()
				.setSkipHeaderRecord(true)
				.setIgnoreHeaderCase(true)
				.setTrim(true)
				.build();

		try(BufferedReader bufReader = new BufferedReader(new InputStreamReader(file.getInputStream(),StandardCharsets.UTF_8));
				CSVParser parser = new CSVParser(bufReader,format)
				)
		{

			//BufferedReader bufReader = new BufferedReader(new InputStreamReader(file.getInputStream(),StandardCharsets.UTF_8));
			//CSVParser parser = new CSVParser(bufReader,format);
			int validTxnsCnt=0;
			int recordCnt=0;

			for(CSVRecord record:parser)
			{
				TransactionDto dto = new TransactionDto();
				dto.setAccountId(record.get("accountId"));
				dto.setAmount(Double.parseDouble(record.get("amount")));
				dto.setTxnType(record.get("txnType"));

				Set<ConstraintViolation<TransactionDto>> violations = validator.validate(dto);

				if(!violations.isEmpty())
				{
					String errMesg="";
					for(ConstraintViolation<TransactionDto> v1 :violations )
					{
						errMesg=errMesg+" " + v1.getPropertyPath()+":"+v1.getMessage();
					}
					dto.setResult(errMesg);
				}
				else
				{
					validTxnsCnt++;
				}
				dto.setRecId(recordCnt++);
				Transactions.add(dto);		        		
			}

			ExecutorService executor = Executors.newFixedThreadPool(10);
			List<Future<TransactionDto>> results = new ArrayList<>();
			int i = 1;

			if(validTxnsCnt > 0)
			{
				for (TransactionDto txn : Transactions)				
				{
					if(txn.getResult() == null || txn.getResult().isEmpty()) {
						TransactionTask t1 = new TransactionTask(txn,i++,txnRepository,accRepo);
						Future<TransactionDto> res = executor.submit(t1);
						results.add(res);				
					}
				}
				executor.shutdown();
				executor.awaitTermination(1,TimeUnit.MINUTES);

				for(Future<TransactionDto> r:results)

				{
					try {
						TransactionDto res = r.get();
						Transactions.set(res.getRecId(),res);
						LOGGER.info("Txn Details - "+ res.toString() );
						
					} catch (ExecutionException e) {
						e.printStackTrace();
					}
				}
			}


		}
		catch(FileNotFoundException e)
		{
			LOGGER.error("FileNotFoundException in processBulkTransactions:"+e.getMessage());
		}
		catch(Exception e)
		{
			LOGGER.error("Exception in processBulkTransactions:"+e.getMessage());
		}
		finally
		{
		
		}
		return Transactions;
	}


}
