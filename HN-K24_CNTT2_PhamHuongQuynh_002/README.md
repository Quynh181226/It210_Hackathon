# Gadget Management Module (Spring MVC + Thymeleaf)

Module quan ly thiet bi cho cua hang dien thoai/may tinh, su dung luu tru tam thoi trong bo nho (khong dung CSDL).

## Tinh nang

- Hien thi danh sach thiet bi bang Thymeleaf table.
- Them moi, cap nhat, xoa thiet bi (co confirm truoc khi xoa).
- Validation:
  - `productName`: bat buoc, 3-100 ky tu.
  - `brand`: bat buoc.
  - `stockQuantity`: so nguyen >= 0.
- Tim kiem theo `productName` hoac `brand` (khong phan biet hoa thuong).
- Upload anh `.jpg`/`.png` khi them sua.
- Hien thi thumbnail va anh mac dinh khi chua upload.

## Duong dan chinh

- Danh sach: `/gadgets`
- Them moi: `/gadgets/new`
- Chinh sua: `/gadgets/{id}/edit`
- Xoa: `/gadgets/{id}/delete` (POST)

Trang `/` tu dong redirect ve `/gadgets`.

## Cau hinh upload

- Multipart da duoc bat trong `WebAppInitializer`.
- Anh upload duoc luu vao thu muc:
  - Windows: `%USERPROFILE%\\gadget-uploads`
  - Linux/macOS: `$HOME/gadget-uploads`
- URL truy cap anh upload: `/uploads/{fileName}`

## Chay du an

```powershell
.\gradlew.bat clean test
.\gradlew.bat clean build
```

Sau do deploy file WAR trong `build\libs\demo-1.0-SNAPSHOT.war` len server Servlet (Tomcat 10.1+).

