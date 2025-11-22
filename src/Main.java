
public class Main {
public static void main(String [] args) {
	System.out.println("rrrr");

	// 1. Create the idw static method.
	// 2. Pass the 2d array as an argument into the idw method.
	// 3. Find a way to get the null values (Double.NaN) values using the if condition.
	// 4. For each null values, get all known values and use it to calculate the weighted values.
	// 5. In each null value context, 
	//   - Calculate the weight values and it's sum 
	//   - Calculate the product of each weight values and known double value in the array.
	// 6. Find a way to replace the null values with calculated values in the copied array.
	
	
	
	double[][] twoDArray= {
			{
				12.0, Double.NaN, Double.NaN,	
			},
			{
				45.20, 203.40, Double.NaN
			}
	};
	
	
	// 2. Pass the 2d array as an argument into the idw method.
	double[] [] changed_2d_array=idw(twoDArray); 
	
	for (int i = 0; i < changed_2d_array.length; i++) {
	for (int j = 0; j < changed_2d_array[0].length; j++) {
		System.out.printf("%2f", changed_2d_array[i][j]);
	}
	System.out.println();
}
}



//1.  Create the idw static method.
public static double[][] idw(double[][] data){     
	// this represents the rows of the 2d Array
	int twoDArrayRows = data.length;
	int twoDArrayColumns = data[0].length; // this presents the columns of the 2d Array

	int power_parameter=2;
	
	
	
	for (int k = 0; k < twoDArrayRows; k++) {
		for (int l = 0; l < twoDArrayColumns; l++) {
			

			// 3. Find a way to get the null values (Double.NaN) values using the if condition.
			if(Double.isNaN(data[k][l])) {

				double total_weight = 0;
				double total_weight_and_known_coord=0;
				for (int m= 0; m < twoDArrayRows; m++) {
					for (int n = 0; n < twoDArrayColumns; n++) {
		// 4. For each null values, get all known values and use it to calculate the weighted values.
						if(!Double.isNaN(data[m][n])) {

		// 5. In each null value context, 
		//   - Calculate the weight values and it's sum 
		//   - Calculate the product of each weight values and known double value in the array.					
							int x = m-k; //
							int y = n-l; //
							double euclidean_distance=Math.sqrt((x*x)+(y*y));
							
						
							double current_weight=1/Math.pow(euclidean_distance, power_parameter);
							
							
							
							
							total_weight = total_weight+current_weight;
							total_weight_and_known_coord = total_weight_and_known_coord+(current_weight*data[m][n]);
						}
					}
		// 6. Find a way to replace the null values with calculated values in the copied array.
					data[k][l]=total_weight_and_known_coord/total_weight;
				}
			}
		}
		}
	

	
	return data;
}
}

