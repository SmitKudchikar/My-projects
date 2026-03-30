# 🔐 Java Password Manager

A secure **console-based password manager** built using Core Java.
This application allows users to safely store, retrieve, and manage credentials using encryption and authentication.

---

## 🚀 Features

* 🔑 Master password authentication (SHA-256 hashing)
* 🔐 AES encryption for storing passwords securely
* ➕ Add new credentials (website, username, password)
* 📄 View saved credentials (with decryption)
* 🔍 Search credentials by website
* ❌ Delete stored credentials
* 💾 File-based data persistence

---

## 🛠️ Tech Stack

* Java (Core Java)
* OOP (Object-Oriented Programming)
* File Handling (Serialization)
* Cryptography:

  * AES (Encryption/Decryption)
  * SHA-256 (Password Hashing)

---

## 📁 Project Structure

```
PasswordManager/
│
├── Main.java              # Main application (CLI + Menu)
├── AuthService.java       # Handles authentication & hashing
├── EncryptionUtil.java    # AES encryption/decryption
├── FileService.java       # File read/write operations
├── Credential.java        # Data model class
├── credentials.dat        # Stored encrypted credentials
└── master.dat             # Master password hash
```

---

## ⚙️ How to Run

### 1. Clone the repository

```
git clone https://github.com/your-username/your-repo-name.git
cd your-repo-name
```

### 2. Compile the project

```
javac *.java
```

### 3. Run the application

```
java Main
```

---

## 🔐 Security Details

* Master password is hashed using **SHA-256**
* Stored passwords are encrypted using **AES**
* Sensitive data is never stored in plain text

---

## 📌 Future Improvements

* 🔒 Hide password input in console
* 🔁 Limit login attempts
* 🔑 Password generator
* 🖥️ GUI version using JavaFX or Swing
* ☁️ Cloud storage integration

---

## 📷 Sample Output

```
==== PASSWORD MANAGER ====
1. Add Password
2. View All
3. Search
4. Delete
5. Exit
```

---

## 🧑‍💻 Author

**Smit Kudchikar**

---

## ⭐ Contribute

Feel free to fork this repository and improve it!

---

## 📜 License

This project is open-source and available under the MIT License.
