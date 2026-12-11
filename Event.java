public class Event {
    public String name, date, time, location, category, type, imageFile, organizer;
    public int price;
    public Event(String n,String d,String l,String c,String t,int p){this(n,d,"10:00 AM",l,c,t,p,"techne.jpg.png","Tickore");}
    public Event(String n,String d,String l,String c,String t,int p,String image){this(n,d,"10:00 AM",l,c,t,p,image,"Tickore");}
    public Event(String n,String d,String tm,String l,String c,String t,int p,String image,String org) { name=n; date=d; time=tm; location=l; category=c; type=t; price=p; imageFile=image; organizer=org; }
}