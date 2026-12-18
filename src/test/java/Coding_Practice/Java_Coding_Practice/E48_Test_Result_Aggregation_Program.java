package Coding_Practice.Java_Coding_Practice;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class E48_Test_Result_Aggregation_Program {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		List<String> results = Arrays.asList(
				"Login:PASS",
				"Search:FAIL",
				"Login:PASS",
				"Payment:FAIL",
				"Search:PASS",
				"Login:FAIL",
				"Payment:PASS",
				"Search:FAIL"
				);
		Map<String, Integer> totalMap = new HashMap<>();
		Map<String, Integer> passMap = new HashMap<>();
		Map<String, Integer> failMap = new HashMap<>();
		
		for (String s : results) {
		
		String[] arr = s.split(":");
		String test = arr[0];
		String status = arr[1];
		
		totalMap.put(test,
		totalMap.getOrDefault(test, 0) + 1);
		
		if ("PASS".equals(status)) {
		passMap.put(test,
		passMap.getOrDefault(test, 0) + 1);
		
		
		} else {
		failMap.put(test,
		failMap.getOrDefault(test, 0) + 1);
		}
		}
		
		for (String test : totalMap.keySet()) {
		
		int total = totalMap.get(test);
		int pass = passMap.getOrDefault(test, 0);
		int fail = failMap.getOrDefault(test, 0);
	
		double failurePercent =
		(fail * 100.0) / total;
	
		System.out.printf(
		"%-8s Total: %d Pass: %d Fail: %d Failure%%: %.2f%n",
		test, total, pass, fail, failurePercent);

	}}

}
