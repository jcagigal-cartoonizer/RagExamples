package com.cartoonizer.rag.questions;

public class QuestionScreenGeneric {
    public static String getQuestionScreenGeneric(String screenName, String packageName, String baseUrl, String query, String components, String items) {
        return QUESTION_SCREEN_GENERIC.replaceAll("__SCREEN__", screenName).replaceAll("__PACKAGE_NAME__", packageName).replaceAll("__BASE_URL__", baseUrl)
                .replaceAll("__QUERY__", query).replaceAll("__COMPONENTS__", components).replaceAll("__COMPONENTS__", items);
    }
    private static final String QUESTION_SCREEN_GENERIC =
            """
Generate a JatPack Compose composable named __SCREEN__Screen and all needed needed classes. The package for all code should be __PACKAGE_NAME__.
Produce a **fully cleaned, compile-ready code** that I can paste into Android Studio following these rules:
- Use latest version of JetPack Compose for the UI. 
- Follow best practices for Compose
- Use UiState, UiEvents and UiEffects for user interaction
- Use Compose Material3 for the style
- Create the following Modifiers in a single file called AppModifiers.kt. You should use them for each indicated component:
    - AppButtonModifier: padding 6.dp. Use it for buttons
    - AppTextModifier: padding 6.dp. Use it for text components.
    - AppCardModifier: background(Color(0xFFffffff)),fillMaxWidth, elevation 2.dp. Use it for Card components.
    - AppTitleModifier: background(Color(0xFFffb7c5)), padding 6.dp, fillMaxWidth. Use it for the first text component inside Card components.
    - AppContentModifier: Modifier.background(Color(0xFFffffff)). Use it for the second text component inside Card components.
- The __SCREEN__ should have these components:
    __COMPONENTS__
- Use retrofit2 with GsonConverterFactory to download the data
- Create a RetrofitProvider called __SCREEN__RetrofitProvider and an ApiService called __SCREEN__ApiService with package __PACKAGE_NAME__.repository for loading the LazyVerticalGrid data
- The response should be a class called __SCREEN__List that contains a List of __SCREEN__Item objects
- __ITEMS__
- The LazyVerticalGrid should get its data with __SCREEN__ApiService
- The API call should be made using retrofit2 with baseUrl = __BASE_URL__ and GET = __QUERY__ 
- Use retrofit gson converter 
- Add all necessary import clauses to every class or composable created.
- Put a comment (use //) at the beginning of each file with the path of the file from the root folder. For instance: // app/com/example/app/ui/home/__SCREEN__
- no explanatory text

            """;
}
