public class Orders{
	public String orderId, orderDescription, bill, address, status, customerId;
	
	public Orders(String i,String dec, String b, String a, String s, String c){
		orderId = i;
		orderDescription = dec;
		bill = b;
		address = a;
		status = s;
		customerId = c;
	}
	
	public String toString(){
		return orderId+"\t"+orderDescription+"\t"+bill+"\t"+address+"\t"+status+"\t"+customerId+"\n";
	}
}