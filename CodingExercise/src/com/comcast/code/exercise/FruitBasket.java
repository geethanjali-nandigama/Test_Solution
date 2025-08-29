package com.comcast.code.exercise;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Scanner;
import java.util.stream.Collectors;

public class FruitBasket {

	public static String filePath;
	public static List<Fruits> fruitsList = new ArrayList<Fruits>();
	public static Map<String, Integer> typesOfFruit = new HashMap<String, Integer>();

	public static void main(String args[]) {

		// To get the input file details from the console
		Scanner reader = new Scanner(System.in);
		System.out.println("Please enter the path to the file");
		filePath = reader.next();
		reader.close();

		FruitBasket.loadInput(filePath);
		FruitBasket.consolidateInputData();

		FruitBasket obj = new FruitBasket();
		obj.printTotalAndTypeFruitsCount();
		obj.printFruitsCountByType();
		obj.printFruitDetails();
		obj.printFruitByBasketDays(3);

	}

	/**
	 * To load the data from the given input path
	 * 
	 * @param filePath
	 * @return
	 */
	private static List<Fruits> loadInput(String filePath) {
		BufferedReader br = null;
		String line = "";
		String cvsSplitBy = ",";
		try {

			br = new BufferedReader(new FileReader(filePath));
			while ((line = br.readLine()) != null) {
				String[] values = line.split(cvsSplitBy);
				// To skip the header line from loading into the list
				if (!values[0].contentEquals("name")) {
					fruitsList.add(new Fruits(values[0], Integer.parseInt(values[1]), values[2], values[3],
							Integer.parseInt(values[4])));
				}

			}
		} catch (FileNotFoundException f) {
			System.out
					.println("File could not be found at the given path. Please provide valid file path to continue.");
			System.exit(0);
		} catch (NumberFormatException e) {
			System.out.println("Invalid data in the file");
		} catch (IOException e) {
			System.out.println("Unable to read the file");
			System.exit(0);
		} finally {
			try {
				br.close();
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
		return fruitsList;

	}

	/**
	 * To consolidate the fruits count by its name, shape, color and days in the
	 * basket
	 */
	private static void consolidateInputData() {
		List<Fruits> finalFruitsList = new ArrayList<Fruits>();
		do {
			String name = fruitsList.get(0).getName();
			int size = fruitsList.get(0).getSize();
			String color = fruitsList.get(0).getColor();
			String shape = fruitsList.get(0).getShape();
			int days = fruitsList.get(0).getDays();

			for (int i = 1; i < fruitsList.size(); i++) {
				// sum the fruit size value based on name, color, shape and days
				if ((name.contentEquals(fruitsList.get(i).getName()))
						&& (color.contentEquals(fruitsList.get(i).getColor()))
						&& (shape.contentEquals(fruitsList.get(i).getShape()))
						&& (days == fruitsList.get(i).getDays())) {

					size = size + fruitsList.get(i).getSize();
					fruitsList.remove(i);
				}
			}
			finalFruitsList.add(new Fruits(name, size, color, shape, days));
			fruitsList.remove(0);

		} while (fruitsList.size() > 0);

		fruitsList = finalFruitsList;

	}

	/***
	 * method takes the arrayList of fruits and creates a map to sum the fruits
	 * count by its type
	 * 
	 * total count of size value from the array list give the totalFruitsCount total
	 * no of keys in the map gives the fruit type count
	 * 
	 */
	private void printTotalAndTypeFruitsCount() {
		int totalFruitsCount = 0;
		for (Fruits f : fruitsList) {
			int itemCount = f.getSize();
			totalFruitsCount = totalFruitsCount + itemCount;

			if (typesOfFruit.containsKey(f.getName())) {
				int individualCount = typesOfFruit.get(f.getName()) + itemCount;
				typesOfFruit.put(f.getName(), individualCount);
			} else {
				typesOfFruit.put(f.getName(), itemCount);
			}

		}
		System.out.println("Total number of fruit:" + totalFruitsCount);
		System.out.println("\nTypes of fruit:" + typesOfFruit.size());

	}

	/**
	 * @input typesOfFruit HashMap using the derived 'typesOfFruit' HashMap
	 *        performing the sort using collections and forming a linkedHashMap
	 * 
	 *        prints the sorted HashMap in descending order of fruits count
	 */
	private void printFruitsCountByType() {
		System.out.println("\nThe number of each type of fruit in descending order");
		Map<String, Integer> sortedMap = new HashMap<String, Integer>();
		sortedMap = typesOfFruit.entrySet().stream().sorted(Collections.reverseOrder(Entry.comparingByValue()))
				.collect(Collectors.toMap(Entry::getKey, Entry::getValue, (e1, e2) -> e2, LinkedHashMap::new));
		for (String keyname : sortedMap.keySet()) {
			System.out.println(keyname + "--" + sortedMap.get(keyname));
		}
	}

	/**
	 * @input fruitsList ArrayList
	 * 
	 *        method uses the consolidated 'fruitsList' ArrayList and prints its
	 *        characteristics as per the expected format
	 * 
	 *
	 */
	private void printFruitDetails() {
		System.out.println("\nThe characteristics (size, color, shape, etc.) of each fruit by type");
		for (Fruits f : fruitsList) {
			System.out.println(f.getSize() + " " + f.getName() + ":" + f.getShape() + "," + f.getColor());
		}
	}

	/***
	 * @input fruitsList ArrayList
	 * @param noOfDays
	 * 
	 *                 method filters the ArrayList with no of Days greater than the
	 *                 given input and creates a HashMap with each fruits as a key
	 *                 and total no of fruits as its value
	 */
	private void printFruitByBasketDays(int noOfDays) {
		System.out.println("\nHave any fruits been in the basket for over " + noOfDays + " days?");

		Map<String, Integer> fruitsByGivenDays = new HashMap<String, Integer>();
		boolean flag = false;
		for (Fruits f : fruitsList) {

			if (f.getDays() > noOfDays) {
				flag = true;
				if (fruitsByGivenDays.containsKey(f.getName())) {
					int count = fruitsByGivenDays.get(f.getName()) + f.getSize(); // To sum the total no of fruits
																					// irrespective of other identifiers
					fruitsByGivenDays.put(f.getName(), count);
				} else {
					fruitsByGivenDays.put(f.getName(), f.getSize());
				}
			}
		}

		if (flag) {
			String fruitsList = "";
			for (String keyname : fruitsByGivenDays.keySet()) {
				fruitsList = fruitsList + " and " + (fruitsByGivenDays.get(keyname) + " " + keyname);
			}
			fruitsList = fruitsList.replaceFirst(" and ", "");
			System.out.println(fruitsList + " are over " + noOfDays + " days old");

		} else {
			System.out.println("No fruits" + " are over " + noOfDays + " days old");
		}

	}

}
