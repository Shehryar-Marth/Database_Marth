import java.nio.file.*;
public class MiniDatabaseTest {
 static void check(boolean b){if(!b)throw new AssertionError();}
 public static void main(String[] args)throws Exception{
 Path dir=Files.createTempDirectory("dbtest"), f=dir.resolve("db.tsv");
 try{var d=new MiniDatabase(f);check(d.insert("a","hello\tworld\n\\ä"));check(!d.insert("a","x"));check(new MiniDatabase(f).get("a").orElseThrow().equals("hello\tworld\n\\ä"));check(d.update("a","changed"));check(new MiniDatabase(f).get("a").orElseThrow().equals("changed"));check(d.delete("a"));check(new MiniDatabase(f).count()==0);check(d.insert("a","original"));
 Path blocker=dir.resolve("db.tsv.tmp");
 Files.createDirectory(blocker);
 try {
   try { d.update("a","lost"); throw new AssertionError("Expected IOException"); } catch(java.io.IOException expected) {}
   check(d.get("a").orElseThrow().equals("original"));
   try { d.delete("a"); throw new AssertionError("Expected IOException"); } catch(java.io.IOException expected) {}
   check(d.count()==1);
   try { d.insert("b","lost"); throw new AssertionError("Expected IOException"); } catch(java.io.IOException expected) {}
   check(d.get("b").isEmpty());
   check(new MiniDatabase(f).get("a").orElseThrow().equals("original"));
 } finally { Files.delete(blocker); }
 System.out.println("OK");}finally{Files.deleteIfExists(f);Files.deleteIfExists(dir);}
 }
}
