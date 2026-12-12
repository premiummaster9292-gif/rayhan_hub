RAYHAN HUB — Android Project
============================

এই অ্যাপে তিনটি শর্টকাট আছে:
1. Facebook Lite
2. Atomic Mail
3. Gmail / Google Account

গুরুত্বপূর্ণ:
- এটি একটি lightweight launcher/hub app। তিনটি সার্ভিস একই APK-এর ভেতরে embed করা হয়নি।
- বাটনে চাপ দিলে ফোনে সংশ্লিষ্ট অ্যাপ ইনস্টল থাকলে সেটি খুলবে।
- ইনস্টল না থাকলে Google Play-এর সংশ্লিষ্ট পেজ খুলবে।
- Gmail বাটন Gmail অ্যাপ খোলে। এটি এই Hub-এর ভেতরে আলাদা Google OAuth login তৈরি করে না।
- "Developer Rayhan" লেখা Home Screen-এর নিচের ডান পাশে রাখা হয়েছে।

Android Studio দিয়ে APK বানানোর নিয়ম:
1. Android Studio ইনস্টল করে খুলুন।
2. File > Open নির্বাচন করে এই ZIP extract করা RayhanHub ফোল্ডারটি খুলুন।
3. Gradle Sync শেষ হওয়া পর্যন্ত অপেক্ষা করুন।
4. Build > Build Bundle(s) / APK(s) > Build APK(s) নির্বাচন করুন।
5. APK তৈরি হলে Android Studio-র notification থেকে Locate চাপুন।
6. APK সাধারণত app/build/outputs/apk/debug/app-debug.apk-এ পাওয়া যাবে।

প্রয়োজন:
- Android Studio
- Android SDK 35
- JDK 17 বা তার পরের compatible JDK

Project package: com.rayhan.allinonehub
Minimum Android: Android 6.0 (API 23)
