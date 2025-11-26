package com.nyung.goalkeeper.controller;

import java.sql.Date;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

import com.nyung.goalkeeper.dto.ExpenseDto;
import com.nyung.goalkeeper.dto.GoalDto;
import com.nyung.goalkeeper.service.GoalService;
import com.nyung.goalkeeper.view.ExpenseView;
import com.nyung.goalkeeper.view.GoalView;

public class GoalController {

	private final Integer user_id;

	GoalController(Integer user_id) {
		this.user_id = user_id;
	}

	public static Scanner sc = new Scanner(System.in);
	static GoalService goalService = new GoalService();

	public void execute() {
		boolean isStop = false;

		while (!isStop) {
			GoalView.menu();
			int job = sc.nextInt();

			switch (job) {
			case 1 -> selectAllGoals();
			case 2 -> insertGoal();
			case 3 -> updateGoal();
			case 4 -> deleteGoal();
			case 5 -> isStop = true;
			default -> System.out.println(" ❎잘못된 번호입니다. 다시 선택해주세요");
			}
		}
	}

	private void deleteGoal() {
		List<GoalDto> goalList = goalService.selectAllGoals(user_id);
		if (goalList.size() == 0) {
			System.out.println(" ✅등록된 목표가 없습니다.");
			return;
		}
		GoalView.printAll(goalList);

		System.out.print(" 삭제할 ID 선택 ▶ ");
		Integer goal_id = sc.nextInt();

		boolean check = goalService.checkUser(user_id, goal_id);
		if (!check) {
			System.out.println(" ❎선택된 목표를 찾을 수 없습니다.");
			return;
		}
		
		int result = goalService.deleteGoal(user_id, goal_id);
		if (result > 0)
			System.out.println(" ✅목표가 성공적으로 삭제되었습니다.");
		else
			System.out.println(" ❎목표 삭제에 실패했습니다. 다시 시도해주세요");
	}

	private void updateGoal() {
		List<GoalDto> goalList = goalService.selectAllGoals(user_id);
		if (goalList.size() == 0) {
			System.out.println(" ✅등록된 목표가 없습니다.");
			return;
		}
		GoalView.printAll(goalList);

		GoalDto goal = new GoalDto();
		String data = null;
		int updated = 0;

		System.out.print(" 수정할 ID 선택 ▶ ");
		Integer goal_id = sc.nextInt();
		sc.nextLine();
		goal.setGoal_id(goal_id);

		boolean check = goalService.checkUser(user_id, goal_id);
		if (!check) {
			System.out.println(" ❎선택된 목표를 찾을 수 없습니다.");
			return;
		}

		System.out.print(" 목표명  ▶ ");
		String title = null;
		data = sc.nextLine().trim();
		if (!data.isEmpty()) {
			title = data;
			goal.setTitle(title);
			updated++;
		}

		System.out.print(" 목표금액 ▶ ");
		Double target_amount = null;
		data = sc.nextLine().trim();
		if (!data.isEmpty()) {
			target_amount = Double.parseDouble(data);
			goal.setTarget_amount(target_amount);
			updated++;
		}

//		System.out.print(" 시작일(yyyy-mm-dd) ▶ ");
//		String startDtStr = null;
//		data = sc.nextLine();
//		if (!data.isEmpty()) {
//			startDtStr = data;
//			updated++;
//		}
//
//		System.out.print(" 종료일(yyyy-mm-dd) ▶ ");
//		String endDtStr = null;
//		data = sc.nextLine();
//		if (!data.isEmpty()) {
//			endDtStr = data;
//			updated++;
//		}

		if (updated == 0) {
			System.out.println(" ❎수정된 값이 없습니다.");
			return;
		}
		
		int result = goalService.updateGoal(goal);
		if (result > 0)
			System.out.println(" ✅목표가 성공적으로 수정되었습니다.");
		else
			System.out.println(" ❎목표 수정에 실패했습니다. 다시 시도해주세요");

//		try {
//			if (startDtStr != null) {
//				LocalDate startLocDt = LocalDate.parse(startDtStr);
//				Date startDt = Date.valueOf(startLocDt);
//				goal.setStart_at(startDt);
//			}
//
//			if (endDtStr != null) {
//				LocalDate endLocDt = LocalDate.parse(endDtStr);
//				Date endDt = Date.valueOf(endLocDt);
//				goal.setEnd_at(endDt);
//			}
//
//			int result = goalService.updateGoal(goal);
//			if (result > 0)
//				System.out.println(" ✅목표가 성공적으로 수정되었습니다.");
//			else
//				System.out.println(" ❎목표 수정에 실패했습니다. 다시 시도해주세요");
//
//		} catch (DateTimeParseException e) {
//			System.out.println(" ❎잘못된 날짜입니다.");
//		}
	}

	private void insertGoal() {
		GoalDto goal = new GoalDto();

		sc.nextLine();
		System.out.print(" 목표명  ▶ ");
		String title = sc.nextLine().trim();
		System.out.print(" 목표금액 ▶ ");
		double target_amount = sc.nextDouble();
		System.out.print(" 시작일(yyyy-mm-dd) ▶ ");
		String startDtStr = sc.next();
		System.out.print(" 종료일(yyyy-mm-dd) ▶ ");
		String endDtStr = sc.next();

		try {
			LocalDate startLocDt = LocalDate.parse(startDtStr);
			LocalDate endLocDt = LocalDate.parse(endDtStr);
			Date startDt = Date.valueOf(startLocDt);
			Date endDt = Date.valueOf(endLocDt);

			goal.setUser_id(user_id);
			goal.setTitle(title);
			goal.setTarget_amount(target_amount);
			goal.setStart_at(startDt);
			goal.setEnd_at(endDt);

			int result = goalService.insertGoal(goal);
			if (result > 0)
				System.out.println(" ✅목표가 성공적으로 등록되었습니다.");
			else
				System.out.println(" ❎목표 등록에 실패했습니다. 다시 시도해주세요");

		} catch (DateTimeParseException e) {
			System.out.println(" ❎잘못된 날짜입니다.");
		}
	}

	private void selectAllGoals() {
		List<GoalDto> goalList = goalService.selectAllGoals(user_id);
		if (goalList.size() == 0)
			System.out.println(" ✅등록된 목표가 없습니다.");
		else
			GoalView.printAll(goalList);
	}
}
