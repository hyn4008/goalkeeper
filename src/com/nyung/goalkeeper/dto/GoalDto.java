package com.nyung.goalkeeper.dto;

import java.sql.Date;

import javax.annotation.processing.Generated;

import lombok.Getter;
import lombok.NonNull;
import lombok.Setter;
import lombok.ToString;

@ToString
@Getter
@Setter
public class GoalDto {
	
	@NonNull
	private Integer goal_id;
	@NonNull
	private Integer user_id;
	@NonNull
	private Date start_at;
	private Date end_at;
	@NonNull
	private Double target_amount;
	private Double actual_amount;
	private String achieved; // Y, N, P
	@NonNull
	private String title;
}
