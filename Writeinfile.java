package anjali;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class Writeinfile{
public static void main(String[] args) {
	int num[]= {1,2,3,4,5,6};
	
try {
	FileWriter fw=new FileWriter("C:\\Users\\anjal\\OneDrive\\Documents\\Desktop//neha.txt",true);
fw.write("i am beautiful girl");
for(int i=0;i<=num.length;i++) {
fw.write("my array is : "+num[i] );
}
fw.write("hello everyone i am learning java ");
fw.flush();//to save the data
System.out.println("the data is written");
}
catch(IOException e) {
	e.printStackTrace();
}
}}