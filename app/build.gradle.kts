plugins {
  alias(libs.plugins.android.application)
//  alias(libs.plugins.jetbrains.kotlin.android)
  //id("org.jetbrains.kotlin.android") version "1.9.23"\
  alias(libs.plugins.jetbrains.kotlin.android)
  id ("kotlin-kapt")
  //id("org.jetbrains.kotlin.kapt") version "1.9.23"
  id("com.google.dagger.hilt.android")


}

android {

  namespace = "com.example.myapplication"




  defaultConfig {
    applicationId = "com.example.myapplication"
    minSdkVersion(27)
    targetSdkVersion(30)
    compileSdkVersion(33)
    
    versionCode = 1
    versionName = "1.0"

    testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
  }

  buildTypes {
    release {
      isMinifyEnabled = false
      proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
    }
  }
  compileOptions {
    sourceCompatibility = JavaVersion.VERSION_17
    targetCompatibility = JavaVersion.VERSION_17
  }
  kotlinOptions {
    jvmTarget = "17"
  }
  buildFeatures {
    viewBinding= true
  }
}

dependencies {

//  implementation(libs.androidx.core.ktx)
  implementation("androidx.activity:activity-ktx:1.7.2")
  implementation(libs.androidx.appcompat)
  implementation(libs.material)
  implementation(libs.androidx.activity)
  implementation(libs.androidx.constraintlayout)
  testImplementation(libs.junit)
  androidTestImplementation(libs.androidx.junit)
  androidTestImplementation(libs.androidx.espresso.core)
  implementation ("org.eclipse.paho:org.eclipse.paho.client.mqttv3:1.2.5")
  implementation ("org.eclipse.paho:org.eclipse.paho.android.service:1.1.1")
  implementation ("androidx.localbroadcastmanager:localbroadcastmanager:1.1.0")
  implementation ("com.airbnb.android:lottie:5.0.3")



  //coroutines
  implementation ("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.4.1")
  implementation ("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.4.1")
  implementation ("org.jetbrains.kotlinx:kotlinx-coroutines-play-services:1.1.1")
  implementation  ("androidx.lifecycle:lifecycle-viewmodel-ktx:2.3.0")

  //retrofit2
  implementation ("com.squareup.retrofit2:retrofit:2.9.0")
  implementation ("com.squareup.retrofit2:converter-gson:2.9.0")
  implementation ("com.squareup.okhttp3:logging-interceptor:4.5.0")
  implementation ("com.squareup.retrofit2:adapter-rxjava2:2.5.0")
  implementation ("io.github.chaosleung:pinview:1.4.4")

  implementation ("com.squareup.okhttp3:okhttp:4.9.3")

  implementation ("com.google.dagger:hilt-android:2.48")
  kapt (libs.hilt.android.compiler)




  //Room DB
  //implementation ("androidx.room:room-runtime:2.6.1")
  //kapt ("androidx.room:room-compiler:2.6.1")

  //implementation ("androidx.room:room-ktx:2.6.1")


}