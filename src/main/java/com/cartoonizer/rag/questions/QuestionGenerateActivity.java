package com.cartoonizer.rag.questions;

public class QuestionGenerateActivity {
    public static String getQuestionScreenGeneric(String screenName, String packageName, String baseUrl, String query, String components, String items) {
        return QUESTION_GENERATE_ACTIVITY.replaceAll("__PACKAGE_NAME__", packageName);
    }
    private static final String QUESTION_GENERATE_ACTIVITY =
        """

Generate a production-ready kotlin Android App with an Application app named MainApp and a single activity named MainActivity. The package for all code should be __PACKAGE_NAME__.
Produce a **fully cleaned, compile-ready code** that I can paste into Android Studio following these rules:
- Use clean architecture + ViewModels with the classical folders/packages structure (data, di, domain, navigation, permissions, presentation, ui)
- Use latest version JetPack Compose for the UI. 
- Use UiState, UiEvents and UiEffects for user interaction
- Use Compose Material3 for the style
- Create the AndroidManifest.xml file for the app
- Create an AppModifier file with the following modifiers:
    - AppButtonModifier: padding 6.dp. Use it for buttons
    - AppTextModifier: padding 6.dp, color Color.Black. Use it for text components.
    - AppCardModifier: background(Color(0xFFffffff)),fillMaxWidth. Use it for Card components.
    - AppTitleModifier: background(Color(0xFFffb7c5)), padding 6.dp, fillMaxWidth. Use it for the first text component inside Card components.
    - AppContentModifier: Modifier.background(Color(0xFFffffff)). Use it for the second text component inside Card components.
- Use them in all composables.
- Add two composable screens: Login and Home
- Add a toolbar with 2 Material3 icons that navigate to Home and Login screens when clicked. 
- Home screen: This is the first one to be shown if "logged_in" = true. It should have one Text component and 1 button that does nothing.
    - Login screen: This is the first one to be shown if the user is NOT logged in, with an OutlinedTextField whith label "user" and another with Label "Password" and a Button that calls the funcion login(er, password). 
    - The function login calls an API rest service with baseUrl = `https://haikubarcelona.com/rest/` and POST = `fake_login.php` passing the user and password.
    - Use retrofit2 with a RetrofitProvider and an ApiService for calling the login api.
    - The API will return http code 200 is login succesful or http code 401 if failed.
    - If the api returns http 200, save in preferences the value "logged_in" = true and navigate to the Home screen
    - If the api returns http 401, save in preferences the value "logged_in" = false and show an error message. 
- Use Navigation Compose and a NavHost/NavController with paths to each screen
- Add all necessary import clauses to every class or composable created.
- Put a comment (use //) at the beginning of each file with the path of the file from the root folder. For instance: // app/com/example/app/ui/home/HomeScreen
- Use androidx.compose.material.icons.Icons and androidx.compose.material.icons.filled for the icons
- Use Icons.AutoMirrored.Filled.Login for Login and Icons.Filled.Home for Home
- Add a permissions dialog with permissions for internet and fine and coarse location
- Show this dialog when activity starts if permissions haven't benn approved
- no placeholders
- no duplicated helpers
- no explanatory text

        """;
    
}
