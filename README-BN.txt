HEARTBEAT UPONNASH — Native Android starter

এটি আগের ওয়েব ডেমো নয়; এটি Kotlin + Jetpack Compose ভিত্তিক Native Android project starter।
এতে আলাদা Android screen/navigation, system Back navigation, long scrolling reader screen,
purple/black/gold theme এবং reader-এর শুধু নাম চাওয়ার welcome screen আছে।

APK তৈরি (কম্পিউটার ছাড়া):
1. GitHub-এ নতুন repository তৈরি করুন।
2. এই ZIP extract করে সব ফাইল repository-তে upload করুন।
3. GitHub-এর Actions tab খুলুন।
4. 'Build Android APK' workflow চালান (অথবা main branch-এ push হলেই build হবে)।
5. Build শেষ হলে workflow run-এর Artifacts থেকে heartbeat-uponnash-debug-apk ডাউনলোড করুন।
6. ZIP artifact extract করলে app-debug.apk পাবেন।

গুরুত্বপূর্ণ সীমাবদ্ধতা:
- এই starter এখনো production-ready নয়; Writer authentication, Supabase database, secure Owner/Admin
  permissions, cloud sync, real novel uploads, comments, notifications, full offline book downloads,
  privacy policy এবং release signing যুক্ত করা বাকি।
- Reader name এখন UI-তে নেওয়া হয়; স্থায়ী local save পরের ধাপে যুক্ত করতে হবে।
- APK workflow GitHub-এ upload ও run না করা পর্যন্ত APK তৈরি হবে না।
- Play Store release-এর জন্য আলাদা signing key, testing এবং policy work দরকার।
- কোনো password, private key বা Supabase service-role key repository-তে প্রকাশ করবেন না।
