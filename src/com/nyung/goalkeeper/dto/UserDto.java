package com.nyung.goalkeeper.dto;

import java.sql.Date;

import lombok.Getter;
import lombok.NonNull;
import lombok.Setter;
import lombok.ToString;

@ToString
@Setter
@Getter
public class UserDto {

	@NonNull
	private Integer user_id;
	@NonNull
	private String user_name;
	@NonNull
	private String login_id;
	@NonNull
	private String password;
	@NonNull
	private Date created_at;
}
