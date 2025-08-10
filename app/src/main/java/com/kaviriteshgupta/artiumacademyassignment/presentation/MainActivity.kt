package com.kaviriteshgupta.artiumacademyassignment.presentation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.google.gson.Gson
import com.kaviriteshgupta.artiumacademyassignment.domain.model.Lesson
import com.kaviriteshgupta.artiumacademyassignment.presentation.lessondetail.LessonDetailScreen
import com.kaviriteshgupta.artiumacademyassignment.presentation.lessonlist.LessonListScreen
import com.kaviriteshgupta.artiumacademyassignment.presentation.lessonlist.LessonsViewModel
import com.kaviriteshgupta.artiumacademyassignment.presentation.practice.PracticeViewModel
import com.kaviriteshgupta.artiumacademyassignment.presentation.theme.RiteshGuptaArtiumAcademyAssignmentTheme
import com.kaviriteshgupta.artiumacademyassignment.utils.decode
import dagger.hilt.android.AndroidEntryPoint


@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    private val lessonsViewModel: LessonsViewModel by viewModels()
    private val practiceViewModel: PracticeViewModel by viewModels()


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            RiteshGuptaArtiumAcademyAssignmentTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    AppNavHost(lessonsViewModel, practiceViewModel, Modifier.padding(innerPadding))
                }
            }
        }
    }
}


@Composable
fun AppNavHost(
    lessonsViewModel: LessonsViewModel,
    practiceViewModel: PracticeViewModel,
    modifier: Modifier
) {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "lessonList") {

        composable("lessonList") {
            LessonListScreen(vm = lessonsViewModel, navController = navController, modifier)
        }

        composable(
            route = "lessonDetail/{lesson}",
            arguments = listOf(navArgument("lesson") { type = NavType.StringType })
        ) { backStackEntry ->
            val jsonStr = backStackEntry.arguments?.getString("lesson") ?: ""
            val lesson = Gson().fromJson(jsonStr.decode(), Lesson::class.java)
            LessonDetailScreen(lesson, navController, practiceViewModel, modifier)
        }
    }
}