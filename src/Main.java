

import java.util.Scanner;
public class Main {
    public static void  main(String[] args) {
        boolean run=true;
        while(run){

            Scanner input = new Scanner(System.in);

            System.out.println("Enter the total wealth of person ");
            double total_wealth = input.nextDouble();

            //        prompt the user to tell is he dead or alive;


            System.out.println("Select the manu");
            System.out.println("1. If the deceased has a wife, children, and parents.");
            System.out.println("2. If the deceased has a wife and parents, but no children.");
            System.out.println("3. If the deceased has a wife and children, but no parents.");
            System.out.println("4. If the deceased has only a wife, with no other heirs.");
            System.out.println("5. If the deceased has only children, with no parents or wife.");
            System.out.println("6. If the deceased has only parents, with no wife or children.");
            System.out.println("7. If the deceased has only siblings, with no parents, wife, or children.");
            System.out.println("8. If the deceased has no close heirs.");
            System.out.println("Enter your choice");

            //1st switch variables.
            int no_of_son;
            int no_of_daughter;
            double father_s;
            double mother_s;
            double wife_s;
            double remaining_wealth;
            int total_shares_of_children;
            double daughter_share;
            double son_share;

            //2nd switch variables which is nested
            int no_of_brothers;
            int no_of_sisters;
            int total_share_of_siblings;
            double sisters_share;
            double brothers_share;
            double total_share_sisters;

            int choice = input.nextInt();
            switch (choice) {
                case 1:
                    System.out.println("1. If the deceased has a wife, children, and parents.");
                    System.out.println("Enter the number of sons");
                    no_of_son = input.nextInt();
                    System.out.println("Enter the number of daughters ");
                    no_of_daughter = input.nextInt();

                    father_s = total_wealth * (1.0 / 6.0);
                    mother_s = total_wealth * (1.0 / 6.0);
                    wife_s = total_wealth * (1.0 / 8.0);
                    remaining_wealth = total_wealth - (father_s + mother_s + wife_s);
                    total_shares_of_children = (no_of_son * 2) + no_of_daughter;
                    daughter_share = remaining_wealth / total_shares_of_children;
                    son_share = daughter_share * 2;

                    System.out.println("fathers Share is          |       " + father_s + "Rs");
                    System.out.println("mother Share is           |       " + mother_s + "Rs");
                    System.out.println("wife Share is             |       " + wife_s + "Rs");
                    System.out.println("Each son Share is         |       " + son_share + "Rs");
                    System.out.println("total sons Share is       |       " + son_share * no_of_son + "Rs");
                    System.out.println("Each daughter Share is    |       " + daughter_share + "Rs");
                    System.out.println("total daughters Share is  |       " + daughter_share * no_of_daughter + "Rs");
                    System.out.println("Enter false for terminating and true for continuing the program");
                    run=input.nextBoolean();
                    break;


                case 2:
                    System.out.println("2. If the deceased has a wife and parents, but no children.");
                    wife_s = total_wealth * (1.0 / 4.0);
                    mother_s = total_wealth * (1.0 / 3.0);
                    remaining_wealth = total_wealth - (wife_s + mother_s);

                    System.out.println("fathers Share is          |       " + remaining_wealth + "Rs");
                    System.out.println("mother Share is           |       " + mother_s + "Rs");
                    System.out.println("wife Share is             |       " + wife_s + "Rs");
                    System.out.println("Enter false for terminating and true for continuing the program");
                    run=input.nextBoolean();
                    break;


                case 3:
                    System.out.println("3. If the deceased has a wife and children, but no parents.");
                    System.out.println("Enter the number of sons");
                    no_of_son = input.nextInt();
                    System.out.println("Enter the number of daughters ");
                    no_of_daughter = input.nextInt();

                    wife_s = total_wealth * (1.0 / 8.0);
                    remaining_wealth = total_wealth - (wife_s);
                    total_shares_of_children = (no_of_son * 2) + no_of_daughter;
                    daughter_share = remaining_wealth / total_shares_of_children;
                    son_share = daughter_share * 2;

                    System.out.println("wife Share is             |       " + wife_s + "Rs");
                    System.out.println("Each son Share is         |       " + son_share + "Rs");
                    System.out.println("total sons Share is       |       " + son_share * no_of_son + "Rs");
                    System.out.println("Each daughter Share is    |       " + daughter_share + "Rs");
                    System.out.println("total daughters Share is  |       " + daughter_share * no_of_daughter + "Rs");
                    System.out.println("Enter false for terminating and true for continuing the program");
                    run=input.nextBoolean();
                    break;
                case 4:
                    System.out.println("4. If the deceased has only a wife, with no other heirs.");

                    wife_s = total_wealth * (1.0 / 4.0);
                    remaining_wealth = total_wealth - (wife_s);

                    System.out.println("wife Share is             |       " + wife_s + "Rs");
                    System.out.println("remaining wealth is       |       " + remaining_wealth + "Rs");
                    System.out.println("باقی مال قریبی رشتہ داروں (بھائی، چچا) کو دیا جائے، اگر کوئی نہ ہو تو بیت المال میں جائے گا۔");
                    System.out.println("Enter false for terminating and true for continuing the program");
                    run=input.nextBoolean();
                    break;


                case 5:
                    System.out.println("5. If the deceased has only children, with no parents or wife.");

                    System.out.println("Enter the number of sons");
                    no_of_son = input.nextInt();
                    System.out.println("Enter the number of daughters ");
                    no_of_daughter = input.nextInt();

                    total_shares_of_children = (no_of_son * 2) + no_of_daughter;
                    daughter_share = total_wealth / total_shares_of_children;
                    son_share = daughter_share * 2;

                    System.out.println("Each son Share is         |       " + son_share + "Rs");
                    System.out.println("total sons Share is       |       " + son_share * no_of_son + "Rs");
                    System.out.println("Each daughter Share is    |       " + daughter_share + "Rs");
                    System.out.println("total daughters Share is  |       " + daughter_share * no_of_daughter + "Rs");
                    System.out.println("Enter false for terminating and true for continuing the program");
                    run=input.nextBoolean();
                    break;


                case 6:
                    System.out.println("6. If the deceased has only parents, with no wife or children.");

                    mother_s = total_wealth * (1.0 / 3.0);
                    remaining_wealth = total_wealth - (mother_s);
                    System.out.println("mother Share is           |       " + mother_s + "Rs");
                    System.out.println("father's is               |       " + remaining_wealth + "Rs");
                    System.out.println("Enter false for terminating and true for continuing the program");
                    run=input.nextBoolean();

                    break;


                case 7:
                    System.out.println("7. If the deceased has only siblings, with no parents, wife, or children.");

                    System.out.println("Select Manu");
                    System.out.println("1. If there are only sisters, and they are two or more.");
                    System.out.println("2. If there is only one sister.");
                    System.out.println("3. If both brothers and sisters are present.");
                    System.out.println("Enter your choice 1 to 3");

                    int choice_1 = input.nextInt();
                    switch (choice_1) {

                        case 1:
                            System.out.println("1. If there are only sisters, and they are two or more.");
                            System.out.println("Enter the number of sisters ");
                            no_of_sisters = input.nextInt();
                            total_share_sisters = (2.0 / 3.0) * total_wealth;

                            remaining_wealth = total_wealth - total_share_sisters;
                            System.out.println("Each sister share is    |   " + total_share_sisters / no_of_sisters + "Rs");
                            System.out.println("Total sisters share is  |   " + total_share_sisters + "Rs");
                            System.out.println("the remaining wealth after sisters share will distributed in relatives or in ( بیت المال) which is =  " + remaining_wealth + "Rs");
                            System.out.println("Enter false for terminating and true for continuing the program");
                            run=input.nextBoolean();

                            break;

                        case 2:
                            System.out.println("2. If there is only one sister.");
                            sisters_share = total_wealth * (1.0 / 2.0);
                            remaining_wealth = total_wealth - sisters_share;
                            System.out.println("sister share is   |   " + sisters_share + "Rs");
                            System.out.println("the remaining wealth after sisters share will distributed in relatives or in ( بیت المال) which is =  " + remaining_wealth + "Rs");
                            System.out.println("Enter false for terminating and true for continuing the program");
                            run=input.nextBoolean();

                            break;

                        case 3:
                            System.out.println("3. If both brothers and sisters are present.");
                            System.out.println("Enter the number of brothers");
                            no_of_brothers = input.nextInt();
                            System.out.println("Enter the number of sisters ");
                            no_of_sisters = input.nextInt();

                            total_share_of_siblings = (no_of_brothers * 2) + no_of_sisters;
                            sisters_share = total_wealth / total_share_of_siblings;
                            brothers_share = sisters_share * 2;

                            System.out.println("Each son Share is         |       " + brothers_share + "Rs");
                            System.out.println("total sons Share is       |       " + brothers_share * no_of_brothers + "Rs");
                            System.out.println("Each daughter Share is    |       " + sisters_share + "Rs");
                            System.out.println("total daughters Share is  |       " + sisters_share * no_of_sisters + "Rs");
                            System.out.println("Enter false for terminating and true for continuing the program");
                            run=input.nextBoolean();

                            break;

                        default:
                            System.out.println("Invalid selection! try Again");
                            System.out.println("Enter false for terminating and true for continuing the program");
                            run=input.nextBoolean();

                            break;
                    }
                    break;


                case 8:
                    System.out.println("8. If the deceased has no close heirs.");
                    System.out.println("If the deceased has no parents, wife, children, or siblings, the inheritance will be distributed according to the following principles:\n");

                    System.out.println("1. Distant relatives will be sought, such as:\n");
                    System.out.println("   - Grandfather (if alive)");
                    System.out.println("   - Paternal uncle (if present)");
                    System.out.println("   - Maternal uncle, paternal aunt, maternal aunt, etc.\n");

                    System.out.println("2. If the grandfather is alive:");
                    System.out.println("   - If the deceased has no parents, siblings, or children, but the grandfather is alive, he will inherit the entire estate.\n");

                    System.out.println("3. If there is no grandfather but a paternal uncle is present, the inheritance will be given to him.\n");

                    System.out.println("4. If no close or distant relatives are found, the inheritance will be transferred to the Bait-ul-Mal (Islamic treasury).");
                    System.out.println("   - According to Islamic law, the Bait-ul-Mal utilizes these funds for the needy, orphans, the poor, and charitable purposes.");

                    System.out.println("Enter false for terminating and true for continuing the program");
                    run=input.nextBoolean();

                    break;
                default:
                    System.out.println("Invalid selection! try Again");
                    System.out.println("Enter false for terminating and true for continuing the program");
                    run=input.nextBoolean();
                    break;

            }


        }
    }

}



