startServer:
	javac HashtableMap.java;
	javac -cp .:../junit5.jar DijkstraGraph.java;
	java -jar ../junit5.jar -cp . -c DijkstraGraph;
	javac Frontend.java;
	javac Backend.java;

	javac -cp .:../junit5.jar WebApp.java;
	java -jar ../junit5.jar -cp . -c WebApp

	rm -rf /afs/cs.wisc.edu/p/cs400-web/slu085

	# cp -r . /afs/cs.wisc.edu/p/cs400-web/slu085;
	
	# cp -r . /afs/cs.wisc.edu/p/cs400-web/slu085;


runAllTests:
	javac -cp .:../junit5.jar BackendTests.java;
	javac -cp .:../junit5.jar FrontendTests.java;
	java -jar ../junit5.jar -cp . -c BackendTests;
	java -jar ../junit5.jar -cp . -c FrontendTests;

clean: 
	rm -f *.class;
