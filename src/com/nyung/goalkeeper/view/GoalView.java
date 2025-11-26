package com.nyung.goalkeeper.view;

import java.util.List;

import com.nyung.goalkeeper.dto.ExpenseDto;
import com.nyung.goalkeeper.dto.GoalDto;

public class GoalView {

	public static void menu() {
		System.out.println();

		System.out.println("----------------------------------------------");
		System.out.println("  GoalKeeper와 함께 자산을 관리해요 ✧⁺⸜₍ᐢ.𓂂.ᐢ₎⸝⁺✧ ");
		System.out.println("----------------------------------------------");
		System.out.println(" 1. 목표 조회 ");
		System.out.println(" 2. 목표 입력 ");
		System.out.println(" 3. 목표 수정 ");
		System.out.println(" 4. 목표 삭제 ");
		System.out.println(" 5. 뒤로가기 ");
		System.out.print(" 선택 ▶ ");
	}

	public void print(GoalDto goal) {
		System.out.println("  ID        목표명                  목표금액        누적금액      시작일         종료일      사용량");
		System.out.println("------------------------------------------------------------------------------------------");
		System.out.printf("%4d   %-20s   %10.2f   %10.2f   %10tF   %10tF   %5.2f%%\n", goal.getGoal_id(), goal.getTitle(),
				goal.getTarget_amount(), goal.getActual_amount(), goal.getStart_at(), goal.getEnd_at(),
				goal.getActual_amount() / goal.getTarget_amount() * 100);
	}

	public static void printAll(List<GoalDto> goalList) {
		System.out.println("  ID        목표명                  목표금액        누적금액      시작일         종료일      사용량");
		System.out.println("------------------------------------------------------------------------------------------");
		for (GoalDto goal : goalList) {
			System.out.printf("%4d   %-20s   %10.2f   %10.2f   %10tF   %10tF   %5.2f%%\n", goal.getGoal_id(),
					goal.getTitle(), goal.getTarget_amount(), goal.getActual_amount(), goal.getStart_at(),
					goal.getEnd_at(), goal.getActual_amount() / goal.getTarget_amount() * 100);
		}
	}
}
