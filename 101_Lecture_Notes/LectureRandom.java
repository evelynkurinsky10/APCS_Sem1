/*
    Lecture note example - Random!!
*/

class LectureRandom{
    public static void main(String args[]) {
        // Your Code Goes here!
        int x = (int)(Math.random()*(75-30)+30);
        int y = (int)(Math.random()*(160-80)+80);
        System.out.println((int)(Math.random()*y-x+x));
	}
}
