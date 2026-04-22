package Practice;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.Serializable;

class NFSGame implements Serializable{
	String name;
	int level;
	long score;
	int life;
	public NFSGame(String name, int level, long score, int life) {
		super();
		this.name = name;
		this.level = level;
		this.score = score;
		this.life = life;
	}
}
public class Run1_ser {
public static void main(String[] args) throws IOException {
	NFSGame user1Obj = new NFSGame("deepak", 10, 50000, 2);
	FileOutputStream fileout = new FileOutputStream("./f.txt");
	
	ObjectOutputStream Objout = new ObjectOutputStream(fileout);
	Objout.writeObject(user1Obj);
	System.out.println("====End===");
	
}
}
