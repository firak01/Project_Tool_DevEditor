package use.tool.dev.jgit;

import java.util.Map;

import basic.zBasic.ExceptionZZZ;
import basic.zBasic.util.system.IPrintLevelUserZZZ.PRINTLEVEL;
import basic.zBasic.util.system.SystemSingletonZZZ;
import use.jgit.JgitManagerRemoteMain;

public class JgitManagerRemoteMainDEV {
	public static void main(String[] args) {
		try {
			SystemSingletonZZZ.getInstance().setPrintLevelOverall(PRINTLEVEL.DEBUG);
		
			JgitManagerRemoteMain.main(args);
			
			//Trotzdem bleiben ggfs. noch Threads offen.
			//Analyse welche das sind:
			Map<Thread, StackTraceElement[]> map = Thread.getAllStackTraces();
	
			for (Thread thread : map.keySet()) {

			    if (thread.isAlive() && !thread.isDaemon()) {

			        System.out.println(
			            "Thread: " + thread.getName()
			        );

			        System.out.println(
			            "State: " + thread.getState()
			        );

			        for (StackTraceElement element :
			                thread.getStackTrace()) {

			            System.out.println("  " + element);
			        }
			    }
			}
			
		//Nur als Notlösung, falls sich andere Threads wirklich nicht beenden lassen
		//System.exit(0);
		} catch (ExceptionZZZ e) {
			e.printStackTrace();
		}
	}
}
