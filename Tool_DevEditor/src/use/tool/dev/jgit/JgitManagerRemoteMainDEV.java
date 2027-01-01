package use.tool.dev.jgit;

import java.util.Map;

import use.jgit.JgitManagerRemoteMain;

public class JgitManagerRemoteMainDEV {
	public static void main(String[] args) {
		JgitManagerRemoteMain.main(args);
		

		//Trotzdem bleiben noch Threads offen.
		//Analyse welche das sind:
		Map<Thread, StackTraceElement[]> map =
			    Thread.getAllStackTraces();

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
	}
}
