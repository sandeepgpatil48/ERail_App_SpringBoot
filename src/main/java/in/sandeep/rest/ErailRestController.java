package in.sandeep.rest;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import in.sandeep.request.Passenger;
import in.sandeep.response.Ticket;

@RestController
public class ErailRestController {

	
	private Map<Integer, Ticket> tickets= new HashMap<>();
	// book Ticket logic
	
	@PostMapping(value="/ticket",
			
			consumes = {"application/xml","application/json"},
			produces = {"application/xml","application/json"}
			
			)
	public Ticket bookTicket(@RequestBody Passenger passenger)
	{
	
		Random r = new Random();
		       int ticketId = r.nextInt();
		
		Ticket t = new Ticket();
	    t.setTicketId(ticketId);
	    t.setFrom(passenger.getFrom());
		t.setTo(passenger.getTo());
	    t.setTrainNum(passenger.getTrainNum());
	    t.setTicketStatus("Pending");
	    t.setTicketCost("1000.90");
	
	    tickets.put(ticketId, t);
	
	    System.out.println("Ticket id is PUT method "+ticketId);
	    return t;
	}
	
	
	@GetMapping(value = "/ticket/{ticketId}",
				produces = {"application/xml","application/json"}
			 )
	      
	public Ticket getTicket( @PathVariable Integer ticketId)
	{
	   System.out.println("Ticket is in get methods: "+ticketId);
		
	  if( tickets.containsKey(ticketId)) {
		  return tickets.get(ticketId);
	  }
	   
		return null;
	}
}
