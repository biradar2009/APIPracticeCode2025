package desrialisationArrayWithPOJO;

import deserializationetcall.Lombokclass;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;




@Data
@AllArgsConstructor
@NoArgsConstructor

public class Productlombok {
	private Integer id;
	private String  title;
	private double  price;
	private String description;
	private String category;
	
	private String image;
	private Rating rating;
	@Data
	@AllArgsConstructor
	@NoArgsConstructor
	
	public class Rating{
		private double rate;
		private Integer count;
	}

}
