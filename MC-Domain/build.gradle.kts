plugins {
    alias(libs.plugins.marvelcomics.android.library)
}

android {
    namespace = "dev.normansanchez.mc_domain"
}

dependencies {
    api(libs.coroutines.core)
    implementation(libs.javax.inject)
    implementation(libs.androidx.appcompat)
    implementation(libs.androidx.core.ktx)
    implementation(libs.material)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(libs.androidx.junit)
}
