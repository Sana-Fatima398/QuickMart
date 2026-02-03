public class Items{
	public String id,name,description,price;
	
	public Items(String i,String n, String dec, String p){
		id = i;
		name = n;
		description = dec;
		price = p;
	}
	
	public String toString(){
		return id+"\t"+name+"\t"+description+"\t"+price+"\n";
	}
}