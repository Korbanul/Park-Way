package Classes;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import java.util.*;
import Interfaces.*;

public class Payment1  implements NumberCheck,OTPCheck{
	public static boolean Ncheck(String number)
	{
		if(number.length()==11)
	  {
		return true;
	  } else{
			    return false;
		  }
			  
	  
	}
	public static boolean Ocheck(String number)
	{
		if(number.length()==5)
	  {
		return true;
	  } else{
			    return false;
		  }
			  
	  
	}
	
}
