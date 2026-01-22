package in.co.rays.proj3.exception;


/**
 * Database Exception that occurs when there is 
 * exception in SQL syntax and other exceptions.
 * 
 * @author Nidhi
 * @version 1.0
 */
public class DatabaseException extends Exception {
	
	public DatabaseException(String msg) {
		super(msg);
	}
}
