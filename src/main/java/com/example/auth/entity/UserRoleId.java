package com.example.auth.entity;

import graphql.com.google.common.base.Objects;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

@Embeddable
public class UserRoleId {
	
	@Column(name="user_id")
	private Long  userId;
	
	@Override
	public int hashCode() {
	return Objects.hashCode(userId,roleId);
	
	}

	@Override
	public boolean equals(Object obj) {
        if ( this == obj) return true;
        if( !(obj instanceof UserRoleId)) return false;
        UserRoleId that = (UserRoleId) obj;
        return ( Objects.equal(userId, that.userId) && Objects.equal(roleId, that.roleId));
	
	}

	@Override
	public String toString() {
		return "UserRoleId [userId=" + userId + ", roleId=" + roleId + "]";
	}

	public Long getUserId() {
		return userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
	}

	public Long getRoleId() {
		return roleId;
	}

	public void setRoleId(Long roleId) {
		this.roleId = roleId;
	}

	@Column(name="role_id")
	private Long roleId;
	
	
	

}
