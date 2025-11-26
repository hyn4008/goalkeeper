package com.nyung.goalkeeper.controller;

import java.sql.Date;
import java.time.DateTimeException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

import com.nyung.goalkeeper.dto.ExpenseDto;
import com.nyung.goalkeeper.service.ExpenseService;
import com.nyung.goalkeeper.view.ExpenseView;

public class ExpenseController {

	private final Integer user_id;

	ExpenseController(Integer user_id) {
		this.user_id = user_id;
	}

	public static Scanner sc = new Scanner(System.in);
	static ExpenseService expenseService = new ExpenseService();

	public void execute() {
		boolean isStop = false;

		while (!isStop) {
			ExpenseView.menu();
			int job = sc.nextInt();

			switch (job) {
			case 1 -> {
				// 연도별 조회
				selectByYear();
			}
			case 2 -> {
				// 월별 조회
				selectByMonth();
			}
			case 3 -> {
				// 일별 조회
				selectByDay();
			}
			case 4 -> {
				// 지출 입력
				insertExpense();
			}
			case 5 -> {
				// 지출 수정
				updateExpense();
			}
			case 6 -> {
				// 지출 삭제
				deleteExpense();
			}
			case 7 -> {
				// 뒤로가기
				isStop = true;
			}
			default -> {
				System.out.println(" ❎잘못된 번호입니다. 다시 선택해주세요");
			}
			}
		}

	}

	private void deleteExpense() {
		List<ExpenseDto> expenseList = selectAll();
		if (expenseList.size() == 0) {
			System.out.println(" ✅기록된 지출이 없습니다.");
			return;
		}
		ExpenseView.printAll(expenseList);
		
		System.out.print(" 삭제할 ID 선택 ▶ ");
		Integer expense_id = sc.nextInt();
		
		boolean check = expenseService.checkUser(user_id, expense_id);
		if (!check) {
			System.out.println(" ❎지출 내역을 찾을 수 없습니다.");
			return;
		}
		
		int result = expenseService.deleteExpense(user_id, expense_id);
		if (result > 0)
			System.out.println(" ✅지출이 성공적으로 삭제되었습니다.");
		else
			System.out.println(" ❎지출 삭제에 실패했습니다. 다시 시도해주세요");
	}

	private void updateExpense() {
		List<ExpenseDto> expenseList = selectAll();
		if (expenseList.size() == 0) {
			System.out.println(" ✅기록된 지출이 없습니다.");
			return;
		}
		ExpenseView.printAll(expenseList);

		ExpenseDto expense = new ExpenseDto();
		String data = null;
		int updated = 0;  // 수정된 컬럼 개수 (0개이면 수정 X)
		
		System.out.print(" 수정할 ID 선택 ▶ ");
		Integer expense_id = sc.nextInt();
		expense.setExpense_id(expense_id);
		sc.nextLine();
		
		boolean check = expenseService.checkUser(user_id, expense_id);
		if (!check) {
			System.out.println(" ❎지출 내역을 찾을 수 없습니다.");
			return;
		}

		System.out.print(" 날짜(yyyy-mm-dd) ▶ ");
		String date = null;
		data = sc.nextLine().trim();
		if (!data.isEmpty()) {
			date = data;
			updated++;
		}

		System.out.print(" 지출금액 ▶ ");
		Double amount = null;
		data = sc.nextLine().trim();
		if (!data.isEmpty()) {
			amount = Double.parseDouble(data);
			expense.setAmount(amount);
			updated++;
		}

		System.out.println(" 카테고리");
		System.out.println(" ᄂ 1.식비  2.교통  3.쇼핑  4.생활  5.여가  6.고정비  7.기타");
		System.out.print(" ▶ ");
		Integer category_id = null;
		data = sc.nextLine().trim();
		if (!data.isEmpty()) {
			category_id = Integer.parseInt(data);
			expense.setCategory_id(category_id);
			updated++;
		}

		System.out.print(" 메  모 ▶ ");
		String memo = null;
		data = sc.nextLine().trim();
		if (!data.isEmpty()) {
			memo = data;
			expense.setMemo(memo);
			updated++;
		}
		
		if (updated == 0) {
			System.out.println(" ❎수정된 값이 없습니다.");
			return;
		}

		// 날짜 유효성 검사
		try {
			if (date != null) {
				LocalDate locDt = LocalDate.parse(date);
				Date dt = Date.valueOf(locDt);
				expense.setRecord_date(dt);
			}
			int result = expenseService.updateExpense(expense);
			if (result > 0)
				System.out.println(" ✅지출이 성공적으로 수정되었습니다.");
			else
				System.out.println(" ❎지출 수정에 실패했습니다. 다시 시도해주세요");
			
		} catch (DateTimeParseException e) {
			System.out.println(" ❎잘못된 날짜입니다.");
		}
	}

	private List<ExpenseDto> selectAll() {
		return expenseService.selectAll(user_id);
	}

	private void insertExpense() {
		System.out.print(" 날짜(yyyy-mm-dd) ▶ ");
		String date = sc.next();
		System.out.print(" 지출금액 ▶ ");
		double amount = sc.nextDouble();
		System.out.println(" 카테고리");
		System.out.println(" ᄂ 1.식비  2.교통  3.쇼핑  4.생활  5.여가  6.고정비  7.기타");
		System.out.print(" ▶ ");
		int category_id = sc.nextInt();
		sc.nextLine();
		System.out.print(" 메  모 ▶ ");
		String memo = sc.nextLine().trim();

		// 날짜 유효성 검사
		try {
			LocalDate locDt = LocalDate.parse(date);
			Date dt = Date.valueOf(locDt);

			int result = expenseService.insertExpense(user_id, dt, amount, category_id, memo);
			if (result > 0)
				System.out.println(" ✅지출이 성공적으로 기록되었습니다.");
			else
				System.out.println(" ❎지출 기록에 실패했습니다. 다시 시도해주세요");

		} catch (DateTimeParseException e) {
			System.out.println(" ❎잘못된 날짜입니다.");
		}
	}

	private void selectByDay() {
		System.out.print(" 년(yyyy) ▶ ");
		int year = sc.nextInt();
		System.out.print(" 월 ▶ ");
		int month = sc.nextInt();
		System.out.print(" 일 ▶ ");
		int day = sc.nextInt();

		// 날짜 유효성 검사
		try {
			// MM -> 00MM으로 변환됨 (의도한 날짜가 아니므로 Exception 처리)
			if (year < 1900 || year > LocalDate.now().getYear())
				throw new DateTimeException(" ❎잘못된 날짜입니다.");
			
			LocalDate startLocDt = LocalDate.of(year, month, day); // 해당일
			LocalDate endLocDt = startLocDt.plusDays(1); // 다음날

			Date startDt = Date.valueOf(startLocDt);
			Date endDt = Date.valueOf(endLocDt);
			
			List<ExpenseDto> expenseList = expenseService.selectByPeriod(user_id, startDt, endDt);
			if (expenseList.size() == 0)
				System.out.println(" ✅입력한 날짜에 기록된 지출이 없습니다.");
			else
				ExpenseView.printAll(expenseList);
		} catch (DateTimeException e) {
			System.out.println(" ❎잘못된 날짜입니다.");
		}

	}

	private void selectByMonth() {
		System.out.print(" 년(yyyy) ▶ ");
		int year = sc.nextInt();
		System.out.print(" 월 ▶ ");
		int month = sc.nextInt();

		// 날짜 유효성 검사
		try {
			// MM -> 00MM으로 변환됨 (의도한 날짜가 아니므로 Exception 처리)
			if (year < 1900 || year > LocalDate.now().getYear())
				throw new DateTimeException(" ❎잘못된 날짜입니다.");
			
			LocalDate startLocDt = LocalDate.of(year, month, 1); // 해당 월의 1일
			LocalDate endLocDt = startLocDt.plusMonths(1); // 해당 월의 말

			Date startDt = Date.valueOf(startLocDt);
			Date endDt = Date.valueOf(endLocDt);
			
			List<ExpenseDto> expenseList = expenseService.selectByPeriod(user_id, startDt, endDt);
			if (expenseList.size() == 0)
				System.out.println(" ✅입력한 월에 기록된 지출이 없습니다.");
			else
				ExpenseView.printAll(expenseList);
		} catch (DateTimeException e) {
			System.out.println(" ❎잘못된 날짜입니다.");
		}
	}

	private void selectByYear() {
		System.out.print(" 년(yyyy) ▶ ");
		int year = sc.nextInt();

		// 날짜 유효성 검사
		try {
			// MM -> 00MM으로 변환됨 (의도한 날짜가 아니므로 Exception 처리)
			if (year < 1900 || year > LocalDate.now().getYear())
				throw new DateTimeException(" ❎잘못된 날짜입니다.");
			
			LocalDate startLocDt = LocalDate.of(year, 1, 1); // 해당 연도 시작일
			LocalDate endLocDt = startLocDt.plusYears(1); // 해당 연도의 말일

			Date startDt = Date.valueOf(startLocDt);
			Date endDt = Date.valueOf(endLocDt);
			
			List<ExpenseDto> expenseList = expenseService.selectByPeriod(user_id, startDt, endDt);
			if (expenseList.size() == 0)
				System.out.println(" ✅입력한 연도에 기록된 지출이 없습니다.");
			else
				ExpenseView.printAll(expenseList);
		} catch (DateTimeException e) {
			System.out.println(" ❎잘못된 날짜입니다.");
		}
	}
}
