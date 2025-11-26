package com.nyung.goalkeeper.dto;

import java.sql.Date;

import lombok.Getter;
import lombok.NonNull;
import lombok.Setter;
import lombok.ToString;

@ToString
@Setter
@Getter
public class ExpenseDto {

	@NonNull
	private Integer expense_id;
	@NonNull
	private Integer user_id;
	@NonNull
	private Integer category_id;
	@NonNull
	private String category_name;
	@NonNull
	private Date record_date;
	@NonNull
	private Double amount;
	private String memo;
}
