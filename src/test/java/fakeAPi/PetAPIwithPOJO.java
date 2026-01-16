package fakeAPi;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@AllArgsConstructor
@NoArgsConstructor
//
public class PetAPIwithPOJO {
	
	
	
private Integer id;
	private String name;
	private String status;
	private List<String> photoUrls;
	private Category category;
	
	private List<Tag> tags;
	
	
	
	@Data
	@AllArgsConstructor
	@NoArgsConstructor
	
	public static class Category{
		private Integer id;
		private String name;
		
		
	}
	
	@Data
	@AllArgsConstructor
	@NoArgsConstructor
	public static class Tag{
		
		private Integer id;
		private String name;
	}
	
	
	
}
