plugins {
 alias(libs.plugins.android)
 alias(libs.plugins.kotlin)
 alias(libs.plugins.compose)
 alias(libs.plugins.ksp)
 alias(libs.plugins.hilt)
}
android {
 namespace="com.devforge.ai"
 compileSdk=36
 defaultConfig {
  applicationId="com.devforge.ai"
  minSdk=26
  targetSdk=36
  versionCode=1
  versionName="0.1.0"
  testInstrumentationRunner="androidx.test.runner.AndroidJUnitRunner"
 }
 buildFeatures { compose=true }
 compileOptions {
  sourceCompatibility=JavaVersion.VERSION_17
  targetCompatibility=JavaVersion.VERSION_17
 }
 kotlinOptions { jvmTarget="17" }
}
dependencies {
 implementation(libs.core)
 implementation(libs.activity)
 implementation(libs.lifecycle)
 implementation(libs.viewmodel)
 implementation(libs.navigation)
 implementation(libs.roomRuntime)
 implementation(libs.roomKtx)
 implementation(platform(libs.composeBom))
 implementation(libs.composeUi)
 implementation(libs.composePreview)
 implementation(libs.material3)
 implementation(libs.materialIcons)
 implementation(libs.hilt)
 implementation(libs.hiltNav)
 implementation(libs.retrofit)
 implementation(libs.moshi)
 implementation(libs.okhttp)
 implementation(libs.coroutines)
 ksp(libs.roomCompiler)
 ksp(libs.hiltCompiler)
 debugImplementation(libs.composeTooling)
}
