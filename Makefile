# Define the main class
MAIN = WebApp

# Define source files (Core App only, ignoring Tests and Placeholders)
# We manually list the essential files to avoid picking up the junk files
SOURCES = \
    WebApp.java \
    Backend.java \
    BackendInterface.java \
    Frontend.java \
    FrontendInterface.java \
    DijkstraGraph.java \
    BaseGraph.java \
    GraphADT.java \
    HashtableMap.java \
    MapADT.java

# Default target
run: compile
	@echo "--------------------------------------------------"
	@echo "Running WebApp on localhost..."
	@echo "--------------------------------------------------"
	java $(MAIN)

# Compile target
compile: $(SOURCES)
	javac $(SOURCES)

# Clean target to remove .class files
clean:
	rm -f *.class