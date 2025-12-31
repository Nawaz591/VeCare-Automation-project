package com.crm.Vecare;

import java.util.Random;

public class GenerateRandomNumber {

	public static void main(String[] args) {
		Random r = new Random();
		int value = r.nextInt(10);
		System.out.println(value);

	}

}
