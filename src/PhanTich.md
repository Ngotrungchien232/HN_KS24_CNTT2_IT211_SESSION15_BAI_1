# Phan Tich - Van Dung Co Ban 1: Phan Quyen Quan Ly Don Hang

## Phan 1 - Phan tich nguyen nhan

### Tai sao tai khoan 'user' van vao duoc /admin/orders?

Cau hinh cu chi co 2 quy tac:

```java
.requestMatchers("/").permitAll()   // Quy tac 1: trang chu ai cung vao duoc
.anyRequest().authenticated()        // Quy tac 2: con lai phai dang nhap
```

**Nguyen nhan goc re:** Quy tac `.anyRequest().authenticated()` chi kiem tra xem nguoi dung DA DANG NHAP hay chua. No KHONG kiem tra vai tro (role) cua nguoi dung la gi.

Khi tai khoan 'user' dang nhap thanh cong, Spring Security coi day la nguoi dung "da xac thuc" (authenticated = true). Vi vay khi truy cap `/admin/orders`, he thong chi hoi "ban da dang nhap chua?" → co → cho vao. No khong hoi them "ban co phai ADMIN khong?".

**Ket qua:** Ca 'user' va 'admin' sau khi dang nhap deu co the vao `/admin/orders` vi cau hinh hien tai KHONG CO bat ky quy tac nao yeu cau vai tro ADMIN cho duong dan /admin/**.

---

## Phan 2 - Giai phap

### Cau hinh SecurityFilterChain da sua

```java
.authorizeHttpRequests(authorize -> authorize
    .requestMatchers("/", "/public/**").permitAll()        // Cong khai
    .requestMatchers("/admin/**").hasRole("ADMIN")          // Chi ADMIN
    .anyRequest().authenticated()                           // Con lai phai dang nhap
)
```

### Thu tu quy tac quan trong

Spring Security doc cac quy tac tu TREN XUONG DUOI va ap dung quy tac DUNG DAU TIEN. Vi vay can dat quy tac cu the truoc, quy tac chung sau:

| Thu tu | Quy tac | Y nghia |
|--------|---------|---------|
| 1 | `/`, `/public/**` → `permitAll()` | Ai cung vao duoc, khong can dang nhap |
| 2 | `/admin/**` → `hasRole("ADMIN")` | Phai dang nhap VA co vai tro ADMIN |
| 3 | `anyRequest()` → `authenticated()` | Cac duong dan khac phai dang nhap |

### Nguoi dung test trong bo nho (In-Memory)

| Username | Password | Role | Co vao /admin/orders khong? |
|----------|----------|------|------------------------------|
| user | password | USER | Khong (bi tu choi 403) |
| admin | password | ADMIN | Co (duoc phep) |

### Ket qua kiem tra sau khi sua

| Duong dan | Chua dang nhap | Dang nhap bang 'user' | Dang nhap bang 'admin' |
|-----------|---------------|----------------------|------------------------|
| `/` | Cho vao | Cho vao | Cho vao |
| `/public/products` | Cho vao | Cho vao | Cho vao |
| `/admin/orders` | Chuyen den trang dang nhap | Tu choi (403 Forbidden) | Cho vao |
| `/user/profile` | Chuyen den trang dang nhap | Cho vao | Cho vao |
