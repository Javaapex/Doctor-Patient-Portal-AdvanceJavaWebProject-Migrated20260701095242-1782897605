# Instructions

- Following Playwright test failed.
- Explain why, be concise, respect Playwright best practices.
- Provide a snippet of code with the fix, if possible.

# Test info

- Name: functional.spec.ts >> UI route /doctor/edit_profile loads
- Location: functional.spec.ts:69:5

# Error details

```
Error: expect(received).toBeLessThan(expected)

Expected: < 400
Received:   503
```

# Page snapshot

```yaml
- generic [active] [ref=e1]:
  - heading "HTTP ERROR 503 Service Unavailable" [level=2] [ref=e2]
  - table [ref=e3]:
    - rowgroup [ref=e4]:
      - 'row "URI: /doctor/edit_profile" [ref=e5]':
        - rowheader "URI:" [ref=e6]
        - cell "/doctor/edit_profile" [ref=e7]
      - 'row "STATUS: 503" [ref=e8]':
        - rowheader "STATUS:" [ref=e9]
        - cell "503" [ref=e10]
      - 'row "MESSAGE: Service Unavailable" [ref=e11]':
        - rowheader "MESSAGE:" [ref=e12]
        - cell "Service Unavailable" [ref=e13]
      - 'row "SERVLET: -" [ref=e14]':
        - rowheader "SERVLET:" [ref=e15]
        - cell "-" [ref=e16]
  - separator [ref=e17]
  - link "Powered by Jetty:// 9.4.53.v20231009" [ref=e18] [cursor=pointer]:
    - /url: https://eclipse.org/jetty
  - separator [ref=e19]
```

# Test source

```ts
  1   | import { test, expect } from '@playwright/test';
  2   | 
  3   | const baseUrl = process.env.BASE_URL || 'http://localhost:62944';
  4   | 
  5   | test('UI route /admin/doctor loads', async ({ page }) => {
  6   |   const response = await page.goto(`${baseUrl}/admin/doctor`);
  7   |   expect(response.status()).toBeLessThan(400);
  8   |   const content = await page.content();
  9   |   expect(content).not.toContain('Service Unavailable');
  10  |   expect(content).not.toContain('Error 503');
  11  |   await expect(page.locator('body')).toBeVisible();
  12  | });
  13  | test('UI route /admin/edit_doctor loads', async ({ page }) => {
  14  |   const response = await page.goto(`${baseUrl}/admin/edit_doctor`);
  15  |   expect(response.status()).toBeLessThan(400);
  16  |   const content = await page.content();
  17  |   expect(content).not.toContain('Service Unavailable');
  18  |   expect(content).not.toContain('Error 503');
  19  |   await expect(page.locator('body')).toBeVisible();
  20  | });
  21  | test('UI route /admin/index loads', async ({ page }) => {
  22  |   const response = await page.goto(`${baseUrl}/admin/index`);
  23  |   expect(response.status()).toBeLessThan(400);
  24  |   const content = await page.content();
  25  |   expect(content).not.toContain('Service Unavailable');
  26  |   expect(content).not.toContain('Error 503');
  27  |   await expect(page.locator('body')).toBeVisible();
  28  | });
  29  | test('UI route /admin/patient loads', async ({ page }) => {
  30  |   const response = await page.goto(`${baseUrl}/admin/patient`);
  31  |   expect(response.status()).toBeLessThan(400);
  32  |   const content = await page.content();
  33  |   expect(content).not.toContain('Service Unavailable');
  34  |   expect(content).not.toContain('Error 503');
  35  |   await expect(page.locator('body')).toBeVisible();
  36  | });
  37  | test('UI route /admin/view_doctor loads', async ({ page }) => {
  38  |   const response = await page.goto(`${baseUrl}/admin/view_doctor`);
  39  |   expect(response.status()).toBeLessThan(400);
  40  |   const content = await page.content();
  41  |   expect(content).not.toContain('Service Unavailable');
  42  |   expect(content).not.toContain('Error 503');
  43  |   await expect(page.locator('body')).toBeVisible();
  44  | });
  45  | test('UI route /admin_login loads', async ({ page }) => {
  46  |   const response = await page.goto(`${baseUrl}/admin_login`);
  47  |   expect(response.status()).toBeLessThan(400);
  48  |   const content = await page.content();
  49  |   expect(content).not.toContain('Service Unavailable');
  50  |   expect(content).not.toContain('Error 503');
  51  |   await expect(page.locator('body')).toBeVisible();
  52  | });
  53  | test('UI route /change_password loads', async ({ page }) => {
  54  |   const response = await page.goto(`${baseUrl}/change_password`);
  55  |   expect(response.status()).toBeLessThan(400);
  56  |   const content = await page.content();
  57  |   expect(content).not.toContain('Service Unavailable');
  58  |   expect(content).not.toContain('Error 503');
  59  |   await expect(page.locator('body')).toBeVisible();
  60  | });
  61  | test('UI route /doctor/comment loads', async ({ page }) => {
  62  |   const response = await page.goto(`${baseUrl}/doctor/comment`);
  63  |   expect(response.status()).toBeLessThan(400);
  64  |   const content = await page.content();
  65  |   expect(content).not.toContain('Service Unavailable');
  66  |   expect(content).not.toContain('Error 503');
  67  |   await expect(page.locator('body')).toBeVisible();
  68  | });
  69  | test('UI route /doctor/edit_profile loads', async ({ page }) => {
  70  |   const response = await page.goto(`${baseUrl}/doctor/edit_profile`);
> 71  |   expect(response.status()).toBeLessThan(400);
      |                             ^ Error: expect(received).toBeLessThan(expected)
  72  |   const content = await page.content();
  73  |   expect(content).not.toContain('Service Unavailable');
  74  |   expect(content).not.toContain('Error 503');
  75  |   await expect(page.locator('body')).toBeVisible();
  76  | });
  77  | test('UI route /doctor/index loads', async ({ page }) => {
  78  |   const response = await page.goto(`${baseUrl}/doctor/index`);
  79  |   expect(response.status()).toBeLessThan(400);
  80  |   const content = await page.content();
  81  |   expect(content).not.toContain('Service Unavailable');
  82  |   expect(content).not.toContain('Error 503');
  83  |   await expect(page.locator('body')).toBeVisible();
  84  | });
  85  | test('UI route /doctor/patient loads', async ({ page }) => {
  86  |   const response = await page.goto(`${baseUrl}/doctor/patient`);
  87  |   expect(response.status()).toBeLessThan(400);
  88  |   const content = await page.content();
  89  |   expect(content).not.toContain('Service Unavailable');
  90  |   expect(content).not.toContain('Error 503');
  91  |   await expect(page.locator('body')).toBeVisible();
  92  | });
  93  | test('UI route /doctor_login loads', async ({ page }) => {
  94  |   const response = await page.goto(`${baseUrl}/doctor_login`);
  95  |   expect(response.status()).toBeLessThan(400);
  96  |   const content = await page.content();
  97  |   expect(content).not.toContain('Service Unavailable');
  98  |   expect(content).not.toContain('Error 503');
  99  |   await expect(page.locator('body')).toBeVisible();
  100 | });
  101 | test('UI route /index loads', async ({ page }) => {
  102 |   const response = await page.goto(`${baseUrl}/index`);
  103 |   expect(response.status()).toBeLessThan(400);
  104 |   const content = await page.content();
  105 |   expect(content).not.toContain('Service Unavailable');
  106 |   expect(content).not.toContain('Error 503');
  107 |   await expect(page.locator('body')).toBeVisible();
  108 | });
  109 | test('UI route /signup loads', async ({ page }) => {
  110 |   const response = await page.goto(`${baseUrl}/signup`);
  111 |   expect(response.status()).toBeLessThan(400);
  112 |   const content = await page.content();
  113 |   expect(content).not.toContain('Service Unavailable');
  114 |   expect(content).not.toContain('Error 503');
  115 |   await expect(page.locator('body')).toBeVisible();
  116 | });
  117 | test('UI route /user_appointment loads', async ({ page }) => {
  118 |   const response = await page.goto(`${baseUrl}/user_appointment`);
  119 |   expect(response.status()).toBeLessThan(400);
  120 |   const content = await page.content();
  121 |   expect(content).not.toContain('Service Unavailable');
  122 |   expect(content).not.toContain('Error 503');
  123 |   await expect(page.locator('body')).toBeVisible();
  124 | });
  125 | test('UI route /user_login loads', async ({ page }) => {
  126 |   const response = await page.goto(`${baseUrl}/user_login`);
  127 |   expect(response.status()).toBeLessThan(400);
  128 |   const content = await page.content();
  129 |   expect(content).not.toContain('Service Unavailable');
  130 |   expect(content).not.toContain('Error 503');
  131 |   await expect(page.locator('body')).toBeVisible();
  132 | });
  133 | test('UI route /view_appointment loads', async ({ page }) => {
  134 |   const response = await page.goto(`${baseUrl}/view_appointment`);
  135 |   expect(response.status()).toBeLessThan(400);
  136 |   const content = await page.content();
  137 |   expect(content).not.toContain('Service Unavailable');
  138 |   expect(content).not.toContain('Error 503');
  139 |   await expect(page.locator('body')).toBeVisible();
  140 | });
  141 | test('Logout', async ({ page }) => {
  142 | });
  143 | 
```