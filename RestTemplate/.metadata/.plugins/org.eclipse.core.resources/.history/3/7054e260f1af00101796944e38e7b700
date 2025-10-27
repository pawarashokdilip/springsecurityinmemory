package java8program;

import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Test {
	public static void main(String[] args) {
		Test.occurrancechater();
		Test.occurascewords();
		Test. occurrenceNumbers();
		Test.longWordFromList();
		
	}
	
	
	public static void occurrancechater()
	{
	  String input="amit sir is good teacher";
	 Map<Character, Long> occurance= input.chars()
			 .mapToObj(n-> (char) n)
			 .collect(Collectors.groupingBy(
					 Function.identity(),
					 Collectors.counting()
					 ));
	 System.out.println(occurance);
	}
	
	public static void occurascewords()
	{
	  List<String> words=Arrays.asList("ashok","suhas","suhas","ydanaya","ydanaya","ashok");
	  Map<String,Long > occurancewords=words.stream()
			  .collect(Collectors.groupingBy(n->n,
					  Collectors.counting()
					  ));
	  
	  System.out.println(occurancewords);
	  
	}
	
	
	public static void occurrenceNumbers() {
	    List<Integer> numbers = Arrays.asList(1, 3, 44, 5, 2, 56, 7, 8, 8);

	    Map<Integer, Long> updatedList = numbers.stream()
	            .collect(Collectors.groupingBy(n -> n,
	            		Collectors.counting()));
	    System.out.println(updatedList);
	
}
// find the largest String of the list	
public static void longWordFromList()
{
	List<String> words=Arrays.asList("mahesh","sadama","suahas","ganeshgaytonde");
	String longword=words.stream()
			.max(Comparator.comparingInt(String::length))
			.orElse("no words found");
	System.out.println("Longest String into the List ="+longword);
}

	
	
	
}
