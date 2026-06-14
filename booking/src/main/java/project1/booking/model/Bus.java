
package project1.booking.model;
public class Bus {
    private int id;
    private String busNumber,source,destination,departureTime,arrivalTime;
    private int totalSeats,availableSeats;
    private double fare;
    public Bus(){}
    public int getId(){return id;}
    public void setId(int id){this.id=id;}
    public String getBusNumber(){return busNumber;}
    public void setBusNumber(String busNumber){this.busNumber=busNumber;}
    public String getSource(){return source;}
    public void setSource(String source){this.source=source;}
    public String getDestination(){return destination;}
    public void setDestination(String destination){this.destination=destination;}
    public String getDepartureTime(){return departureTime;}
    public void setDepartureTime(String departureTime){this.departureTime=departureTime;}
    public String getArrivalTime(){return arrivalTime;}
    public void setArrivalTime(String arrivalTime){this.arrivalTime=arrivalTime;}
    public int getTotalSeats(){return totalSeats;}
    public void setTotalSeats(int totalSeats){this.totalSeats=totalSeats;}
    public int getAvailableSeats(){return availableSeats;}
    public void setAvailableSeats(int availableSeats){this.availableSeats=availableSeats;}
    public double getFare(){return fare;}
    public void setFare(double fare){this.fare=fare;}
}
