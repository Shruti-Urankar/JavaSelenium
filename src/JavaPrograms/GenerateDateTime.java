package JavaPrograms;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class GenerateDateTime {
	public static void main(String[] args) {
		LocalDate date = LocalDate.now();
		//Date Formatter
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		//Today Date
		String todayDate = date.format(formatter);
		System.out.println(todayDate);
		//Date after 120 days
		LocalDate plus = date.plusDays(120);
		String plusDays = plus.format(formatter);
		System.out.println(plusDays);
	}
}

