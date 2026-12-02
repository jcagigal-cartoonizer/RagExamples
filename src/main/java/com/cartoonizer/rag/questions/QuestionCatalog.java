package com.cartoonizer.rag.questions;

public class QuestionCatalog {
    public static final String QUESTION_CATALOG =
            """
Generate a JetPack Compose composable named NameOfScreen and all needed needed classes. The package for all code should be com.example.app.
Produce a **fully cleaned, compile-ready code** that I can paste into Android Studio following these rules:
- Use latest version of JetPack Compose for the UI. 
- Follow best practices for Compose
- Use UiState, UiEvents and UiEffects for user interaction
- Use Compose Material3 for the style
- Create the following Modifiers in a single file called AppModifiers.kt. You should use them for each indicated component:
    - AppButtonModifier: padding 6.dp. Use it for buttons
    - AppTextModifier: padding 6.dp. Use it for text components.
    - AppCardModifier: background(Color(0xFFffffff)),fillMaxWidth, elevation 2.dp. Use it for Card components.
    - AppTitleModifier: background(Color(0xFFffb7c5)), padding 6.dp. Use it for the first text component inside Card components.
    - AppContentModifier: Modifier.background(Color(0xFFffffff)). Use it for the second text component inside Card components.
- The NameOfScreen should have these components:
    - A Column with fillMaxWidth.
    - The Column should have a Text component and a LazyVerticalGrid with 1 column in portrait screen and 2 columns in landscape.
- Each cell in the LazyVerticalGrid should be a Card composable with 2 Text components: `descripcion` with AppTitleModifier, `ampliacion` with AppContentModifier
- The LazyVerticalGrid should get its data from a list of custom objects with 2 fields: `descripcion` and `ampliacion`
- The list of objects should come from an API rest call to a URL that returns a json object with an object NameOfScreenList whith a list of NameOfScreenItem objects with 2 fields: `descripcion` and `ampliacion`
- Use a RetrofitProvider and an ApiService for loading the data
- The API call should be made using retrofit2 with baseUrl = `https://haikubarcelona.com/rest/` and GET = `catalogo_reducido.php` 
- Use converter-kotlinx-serialization, retrofit2-kotlinx-serialization-converter and kotlinx-serialization-json 
- Add all necessary import clauses to every class or composable created.
- Put a comment (use //) at the beginning of each file with the path of the file from the root folder. For instance: // app/com/example/app/ui/home/NameOfScreen
- no explanatory text

            """;
    
}
