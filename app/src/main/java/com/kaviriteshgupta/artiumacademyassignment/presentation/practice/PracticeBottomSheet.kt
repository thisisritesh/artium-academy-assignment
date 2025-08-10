package com.kaviriteshgupta.artiumacademyassignment.presentation.practice

import android.Manifest
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.kaviriteshgupta.artiumacademyassignment.R
import com.kaviriteshgupta.artiumacademyassignment.domain.model.UploadState
import com.kaviriteshgupta.artiumacademyassignment.presentation.theme.PrimaryColor
import com.kaviriteshgupta.artiumacademyassignment.presentation.theme.PrimaryTextColor
import com.kaviriteshgupta.artiumacademyassignment.presentation.theme.SecondaryTextColor
import com.kaviriteshgupta.artiumacademyassignment.presentation.theme.SuccessGreen
import com.kaviriteshgupta.artiumacademyassignment.utils.arePermissionsGranted

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PracticeBottomSheet(showSheet: MutableState<Boolean>, practiceViewModel: PracticeViewModel) {
    val context = LocalContext.current
    val uiState by practiceViewModel.uiState.collectAsState()
    val showRecord by practiceViewModel.showRecordButton.collectAsState()
    val showStop by practiceViewModel.showStopButton.collectAsState()
    val showUpload by practiceViewModel.showUploadButton.collectAsState()
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)


    val permissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions()
    ) { permissions -> }

    if (showSheet.value) {

        if (!arePermissionsGranted(context)) {
            permissionLauncher.launch(
                arrayOf(
                    Manifest.permission.RECORD_AUDIO, Manifest.permission.WRITE_EXTERNAL_STORAGE
                )
            )
        }

        ModalBottomSheet(
            onDismissRequest = { showSheet.value = false }, sheetState = sheetState
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                Text(
                    text = stringResource(R.string.submit_your_practice),
                    color = PrimaryTextColor,
                    style = MaterialTheme.typography.headlineSmall
                )
                Spacer(Modifier.height(20.dp))

                uiState.uploadState.let {
                    when (it) {
                        UploadState.Success -> {
                            practiceViewModel.reset()
                        }

                        is UploadState.Failure -> {
                            Text(stringResource(R.string.upload_failed), color = Color.Red)
                            Button(onClick = {
                                practiceViewModel.resetUpload()
                                practiceViewModel.submitPracticeMock(false)
                            }) {
                                Text(
                                    stringResource(R.string.retry),
                                    style = MaterialTheme.typography.bodySmall
                                )
                            }
                        }

                        UploadState.Idle -> {

                        }

                        is UploadState.Uploading -> {
                            Spacer(Modifier.height(20.dp))
                            LinearProgressIndicator(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 16.dp),
                                progress = { it.progress / 100f },
                                color = PrimaryColor,
                                trackColor = SecondaryTextColor,
                            )
                            Text(
                                "${it.progress}%",
                                style = MaterialTheme.typography.bodySmall,
                                color = SuccessGreen
                            )
                        }
                    }
                }



                if (showRecord) {
                    OutlinedButton(
                        modifier = Modifier
                            .align(Alignment.CenterHorizontally)
                            .fillMaxWidth(),
                        border = BorderStroke(1.dp, PrimaryColor),
                        shape = RoundedCornerShape(8.dp),
                        onClick = {
                            practiceViewModel.startRecording()
                            Toast.makeText(
                                context,
                                context.getString(R.string.recording_started), Toast.LENGTH_SHORT
                            )
                                .show()
                        }) {
                        Text(
                            stringResource(R.string.record_audio),
                            color = PrimaryColor,
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                }

                if (showStop) {
                    OutlinedButton(
                        modifier = Modifier
                            .align(Alignment.CenterHorizontally)
                            .fillMaxWidth(),
                        border = BorderStroke(1.dp, PrimaryColor),
                        shape = RoundedCornerShape(8.dp),
                        onClick = {
                            practiceViewModel.stopRecording()
                            Toast.makeText(
                                context,
                                context.getString(R.string.recording_stopped), Toast.LENGTH_SHORT
                            ).show()
                        }) {
                        Text(
                            stringResource(R.string.stop_recording),
                            color = PrimaryColor,
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                }

                if (showUpload) {
                    Spacer(Modifier.height(20.dp))
                    Text(
                        stringResource(R.string.recorded_file, uiState.filePath),
                        style = MaterialTheme.typography.bodySmall
                    )

                    Spacer(Modifier.height(20.dp))
                    Button(
                        onClick = {
                            practiceViewModel.submitPracticeMock(false)
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp),
                        shape = RoundedCornerShape(8.dp),
                        colors = ButtonColors(
                            PrimaryColor, Color.White, PrimaryColor, PrimaryColor
                        )
                    ) {
                        Text(
                            stringResource(R.string.upload_recording),
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                }
            }
        }
    }
}