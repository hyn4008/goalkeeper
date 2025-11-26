package com.nyung.goalkeeper.view;

import java.util.List;

import com.nyung.goalkeeper.dto.ExpenseDto;

public class ExpenseView {

	public static void menu() {
		System.out.println();

		System.out.println("-------------------------------------------------");
		System.out.println("   GoalKeeper와 함께 자산을 관리해요 ✧⁺⸜₍ᐢ.𓂂.ᐢ₎⸝⁺✧ ");
		System.out.println("-------------------------------------------------");
		System.out.println(" 1. 연도별 지출 조회 ");
		System.out.println(" 2. 월별 지출 조회 ");
		System.out.println(" 3. 일별 지출 조회 ");
		System.out.println(" 4. 지출 입력 ");
		System.out.println(" 5. 지출 수정 ");
		System.out.println(" 6. 지출 삭제 ");
		System.out.println(" 7. 뒤로가기 ");
		System.out.print(" 선택 ▶ ");
	}

	public static void print(ExpenseDto expense) {
		System.out.println("  ID    카테고리     비용        날짜         메모");
		System.out.println("-------------------------------------------------");
		System.out.printf("%3d   %5s   %10.2f   %10tF   %-20s\n", expense.getExpense_id(), expense.getCategory_name(),
				expense.getAmount(), expense.getRecord_date(), expense.getMemo() != null ? expense.getMemo() : "");

	}

	public static void printAll(List<ExpenseDto> expenseList) {
		System.out.println("  ID    카테고리     비용        날짜         메모");
		System.out.println("-------------------------------------------------");
		for (ExpenseDto expense : expenseList) {
			System.out.printf("%3d   %5s   %10.2f   %10tF   %-20s\n", expense.getExpense_id(), expense.getCategory_name(),
					expense.getAmount(), expense.getRecord_date(), expense.getMemo());
		}
	}
}
