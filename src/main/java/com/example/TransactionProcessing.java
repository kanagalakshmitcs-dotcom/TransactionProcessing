package com.example;

import org.slf4j.LoggerFactory;
//import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

import ch.qos.logback.classic.Logger;
import jakarta.annotation.PostConstruct;

@SpringBootApplication
@EnableJpaAuditing
//@EnableJpaRepositories(basePackages = {"com.example.demo", "com.example.auth"})
//@ComponentScan(basePackages = {"com.example.demo", "com.example.auth"})

public class TransactionProcessing {

	private static Logger LOGGER = (Logger) LoggerFactory.getLogger(TransactionProcessing.class);

	/*
	 * @Autowired private TransactionCSVProcessor txnProcessor;
	 * 
	 * @Autowired private TransactionRepository txnRepository;
	 * 
	 * @Autowired private AccountRepository accRepo;
	 */


	public static void main(String[] args) {
		
		LOGGER.info("Welcome to Concurrency Demo Application");
		
		SpringApplication.run(TransactionProcessing.class, args);

		//TransactionCSVProcessor txnProcessor=new TransactionCSVProcessor();	

	}

	@PostConstruct
	public void Process()
	{
		LOGGER.info("Inside PostConstruct - Process Method");
		/*try {
			List<TransactionDto> validTxns = txnProcessor.readAndValidateCsv("E:\\Kanaga\\Workspace\\transactionProcessing\\Input_files\\transactionsNew.csv");

			ExecutorService executor = Executors.newFixedThreadPool(10);
			List<Future<TransactionDto>> results = new ArrayList<>();
			int i = 1;

			for (TransactionDto txn : validTxns)				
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
					LOGGER.info("Txn Details - "+ r.get().toString() );
				} catch (ExecutionException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}

		} catch (IOException e) {
			LOGGER.error("Exception in CSV processor:"+ e);

		} catch (InterruptedException e) {
			LOGGER.error("InterruptedException in CSV processor:"+ e);

		}*/

	}
}
