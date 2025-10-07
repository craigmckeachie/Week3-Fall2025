
# New Project
## Create a New Project

1. In the welcome window, choose "New Project" near the top
2. In the new project window, choose the following options:
    - Name: [enter the name of your project...the name should be PascalCased or Pascal-And-Hyphenated]
    - Location: click the folder icon and navigate to your Pluralsight folder and choose it
    - Check the box: Create Git Repository (this will create a local git repository on your computer)
    - Build System: Maven
    - JDK: (first time) Click in the box to open the drop down > Choose Download JDK > Version 17 > Vendor Amazon Correto 17 the click Select
    - JDK: (every subsequent time) Choose Amazon Correto 17
    - Uncheck: Add sample code
    - Expand "Advanced Settings"
        - GroupId: com.pluralsight
3. Click the "Create" button


## Setup Project
1. Expand the `src\main\java` directory.
2. Right-click on the directory and choose new > Package 
3. Enter com.pluralsight as the package name
4. Right-click on the `com.pluralsight` package and choose new > Class
5. Name the class `App` (or Program)
6. You want to create some blank lines inside the App class so you have somewhere to put your code 
   - Place your cursor after the [ClassName] opening curly brace `{` and hit enter so you have a new line to write code
7. Type `main` and a live code snippet will come up. Select main and hit enter.
8. Type `sout` and hit enter and fill in a string you want to print in double quotes. For example, `System.out.println("ready")`.
9. If you see a banner error indicating your Java JDK is not configured, click on the link on the right `Setup JDK` and choose the version with (2) next to it.


## Commit Your Code

1. Click the "-o-" (commit) icon in the left menu
2. Click the checkbox next to changes to choose all files
3. Click in the large textbox on the bottom left
4. Enter a commit message, for example "initial commit"
5. Click the "Commit" button

## Share on Github

1. In the file menu at the top, Choose Git > Github > Share project on Github
2. In the window, change the repository name to all lowercase. For example change "My-First-Repo" to "my-first-repo"
    - the casing is a best practice for Github repository names but it will still work with other casings
3. In the window, uncheck "private" (we want our repositories to be public)

## Naming Conventions

- ProjectName (ShoppingApp) PascalCasing
- package.name (com.pluralsight) (reverse dns naming)
- ClassName (ShoppingList) PascalCasing
- commit message (initial commit) lowercase
- repository-name (shopping-app)
- localVariable (item) camelCasing