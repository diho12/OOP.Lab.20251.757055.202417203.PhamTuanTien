package hust.soict.dsai.lab01;

public class Months {
	int year =-1;
	String month;
	int monthNum=-1;
	
	public Months(int year,String month) {
		this.year=year;
		this.month=month;
	}
	
	public int getMonth(String month) {
		month= month.toLowerCase();
		switch(month) {
		case "1": case "january": case "jan": case "jan.": return 1;
        case "2": case "february": case "feb": case "feb.": return 2;
        case "3": case "march": case "mar": case "mar.": return 3;
        case "4": case "april": case "apr": case "apr.": return 4;
        case "5": case "may": case "may.": return 5;
        case "6": case "june": case "jun": case "jun.": return 6;
        case "7": case "july": case "jul": case "jul.": return 7;
        case "8": case "august": case "aug": case "aug.": return 8;
        case "9": case "september": case "sep": case "sep.": return 9;
        case "10": case "october": case "oct": case "oct.": return 10;
        case "11": case "november": case "nov": case "nov.": return 11;
        case "12": case "december": case "dec": case "dec.": return 12;
        default: return -1; // invalid input
		}
	}
	private int isLeapYear() {if((year%4== 0 && year%100!= 0) || year%400== 0) return 1; return 0;}
		
	public int getDays() {
		monthNum= getMonth(month);
		switch(monthNum) {
		case 1: case 3: case 5: case 7: case 8: case 10: case 12:
            return 31;
        case 4: case 6: case 9: case 11:
            return 30;
        case 2: if(isLeapYear()==1) return 29 ;return 28; 
        default: return -1;
		}
	}
	
}
