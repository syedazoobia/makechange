package model;

public class Change_Finder {
    private Money money;

    public Change_Finder(Money money){
        this.money = money;
    }

    public int[] noteCounts(int amount){
        
        int[] notes = money.get_notes();
        int[] count = new int [notes.length];

        for(int i=0; i<notes.length; i++){
            if(amount >= notes[i]){
                count[i] = amount / notes[i];
                amount = amount % notes[i];
            }
        }
        return count;
    }

    public void Print_change(int amount){
        int[] notes = money.get_notes();
        int[] count = noteCounts(amount);

        System.out.println("MONEY TO RETURN");
        for(int i=0; i<notes.length; i++){
            if(count[i] > 0){
                System.out.println("Rs. "+notes[i]+ " X " + count[i]);
            }
        }
    }
}
