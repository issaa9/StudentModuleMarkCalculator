1.	class SensorObj{
2.	String name;
3.	Object state; // an attribute of class Object

4.	SensorObj(String sensorName, Object о) {
5.	name=sensorName;
6.	state= о;
7.	}

8.	String getSensorName (){
9.	return name;
10.	}

11.	Object getSensor (){
12.	return state;
13.	}

14.	void showSensorType(){
15.	System.out.println( "The type of the object is  "+state.getClass().getName());
16.	}
17.	}

18.	class SensorDemo {
19.	public static void  main(String args[] ){

20.	SensorObj smokeSensor;

21.	smokeSensor = new SensorObj("Smoke sensor", false) ;

22.	smokeSensor.showSensorType();
23.	boolean v = (Boolean) smokeSensor.getSensor();
24.	System .out.println(smokeSensor.getSensorName()+" : " + v);
25.	System.out.println();

26.	SensorObj humiditySensor = new SensorObj( "Humidity sensor", "Dry" );
27.	humiditySensor.showSensorType();
28.	String str = (String) humiditySensor.getSensor( ) ;
29.	System.out.println (humiditySensor.getSensorName()+": "+ str);

humiditySensor=smokeSensor;
str = (String) humiditySensor.getSensor();