package com.kaviriteshgupta.artiumacademyassignment.presentation.lessonlist

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowForwardIos
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.kaviriteshgupta.artiumacademyassignment.R
import com.kaviriteshgupta.artiumacademyassignment.domain.model.Lesson
import com.kaviriteshgupta.artiumacademyassignment.presentation.theme.BgColor
import com.kaviriteshgupta.artiumacademyassignment.presentation.theme.CardColor
import com.kaviriteshgupta.artiumacademyassignment.presentation.theme.PrimaryColor
import com.kaviriteshgupta.artiumacademyassignment.presentation.theme.PrimaryTextColor
import com.kaviriteshgupta.artiumacademyassignment.utils.LessonState
import com.kaviriteshgupta.artiumacademyassignment.utils.toNavArg

@Composable
fun LessonListScreen(vm: LessonsViewModel, navController: NavController, modifier: Modifier) {
    val lessonState by vm.lessonState.collectAsState()

    Box(
        modifier = modifier
            .background(BgColor)
            .fillMaxSize()
    ) {
        Box {
            Image(
                painter = painterResource(R.drawable.wave),
                contentScale = ContentScale.Crop,
                contentDescription = null,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(300.dp)
            )

            Column {
                Text(
                    modifier = Modifier.padding(
                        start = 16.dp,
                        top = 16.dp,
                        bottom = 0.dp,
                        end = 16.dp
                    ),
                    text = stringResource(R.string.artium), color = PrimaryColor,
                    style = MaterialTheme.typography.headlineLarge
                )
                Text(
                    modifier = Modifier.padding(
                        start = 16.dp,
                        top = 0.dp,
                        bottom = 16.dp,
                        end = 16.dp
                    ),
                    text = stringResource(R.string.academy), color = BgColor,
                    style = MaterialTheme.typography.headlineLarge
                )
            }
        }

        when (lessonState) {
            is LessonState.Success -> {
                LazyColumn(modifier = Modifier.padding(top = 150.dp)) {
                    items((lessonState as LessonState.Success).lessons) { lesson ->
                        LessonCard(lesson) {
                            val lessonArg = lesson.toNavArg()
                            navController.navigate("lessonDetail/$lessonArg")
                        }
                    }
                }
            }

            is LessonState.Error -> {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "Something went wrong!",
                        style = MaterialTheme.typography.headlineSmall,
                        color = Color.Red
                    )
                }
            }

            is LessonState.Loading -> {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator(color = PrimaryColor)
                }
            }
        }

    }
}


@Composable
fun LessonCard(
    lesson: Lesson,
    onClick: (lesson: Lesson) -> Unit
) {
    Card(
        shape = RoundedCornerShape(12.dp),
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 12.dp, vertical = 8.dp)
            .clickable { onClick(lesson) }
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(CardColor)
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            AsyncImage(
                model = lesson.lessonImageUrl,
                contentDescription = "${lesson.lessonTitle} thumbnail",
                modifier = Modifier
                    .size(80.dp)
                    .clip(RoundedCornerShape(8.dp)),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.width(12.dp))

            Column(
                modifier = Modifier
                    .weight(.9f)
                    .align(alignment = Alignment.Top)
            ) {
                Text(
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.padding(horizontal = 16.dp),
                    text = lesson.lessonTitle, color = PrimaryTextColor,
                    style = MaterialTheme.typography.bodyMedium
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    modifier = Modifier.padding(horizontal = 16.dp),
                    text = "Mentor: ${lesson.mentorName}", color = PrimaryTextColor,
                    style = MaterialTheme.typography.bodySmall
                )
            }

            Box(
                modifier = Modifier
                    .weight(.1f)
                    .fillMaxSize()
            ) {
                Icon(
                    imageVector = Icons.Default.ArrowForwardIos,
                    contentDescription = null,
                    tint = PrimaryColor
                )
            }

        }
    }
}