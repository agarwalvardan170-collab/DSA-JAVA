void main(){
  // Scanner sc = new Scanner(System.in);
  // System.out.println("Enter the age");
  // int age = sc.nextInt();
  // if(age>18){
  //   System.out.println("You are eligble to give vote");
  // }
  // else{
  //   System.out.println("You are not eligble to give vote");
  // }
  // int day = 5;
 
  // if(day==1){
  //   System.out.println("Monday");
  // }
  // else if(day==2){
  //   System.out.println("Tuesday");
  // }
  // else if(day==3){
  //   System.out.println("Wednesday");
  // }
  // else if(day==1){
  //   System.out.println("Thursday");
  // }
  // else if(day==5){
  //   System.out.println("Friday");
  // }
  // else if(day==6){
  //   System.out.println("Saturday");
  // }
  // else{
  //   System.out.println("Sunday");
  // }

  ///// Ternary Operator ////////
  // int c =90;
  // String Status = (c>89) ? "hello ji" : "kya hua ji";
  // System.out.println(Status);

  //// switch case ////////
  System.out.println("enter the daynumber");
  Scanner sc = new Scanner(System.in);
  int dayNumber = sc.nextInt();
  switch(dayNumber){
    case 1: System.out.println("Monday");
    break;
    case 2: System.out.println("Tuesday");
    break;
    case 3: System.out.println("Wednesday");
    break;
    case 4: System.out.println("Thursday");
    break;
    case 5: System.out.println("Friday");
    break;
    case 6: System.out.println("Saturday");
    break;
    case 7: System.out.println("Sunday");
    break;
    default:
    System.out.println("hello ji");
  }
  // break - ternimnate the loop directly
  // continue - skip the iteration
  // pass - pass the placeholder satement
}  

