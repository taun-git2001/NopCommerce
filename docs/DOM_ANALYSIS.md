# HTML DOM Analysis - automationexercise.com

Locator strategy for [Automation Exercise](https://automationexercise.com/). Prefer stable `data-qa` attributes and IDs over XPath.

## Home Page

| Element | Selector | Stability |
|---------|----------|-----------|
| Logo | `img[alt='Website for automation practice']` | High |
| Signup / Login link | `a[href='/login']` | High |
| Delete account link | `a[href='/delete_account']` | High |
| Page title | contains `Automation Exercise` | High |

## Signup / Login Page

| Element | Selector | Stability |
|---------|----------|-----------|
| Login email | `input[data-qa='login-email']` | High |
| Login password | `input[data-qa='login-password']` | High |
| Login button | `button[data-qa='login-button']` | High |
| Logged in user text | `//*[contains(text(),'Logged in as')]` | High |
| Logout link | `a[href='/logout']` | High |
| Signup name | `input[data-qa='signup-name']` | High |
| Signup email | `input[data-qa='signup-email']` | High |
| Signup button | `button[data-qa='signup-button']` | High |

## Account Information Page

| Element | Selector | Stability |
|---------|----------|-----------|
| Gender Mr | `input[value='Mr']` | High |
| Password | `input[data-qa='password']` | High |
| Date of birth day | `select[data-qa='days']` | High |
| Date of birth month | `select[data-qa='months']` | High |
| Date of birth year | `select[data-qa='years']` | High |
| First name | `input[data-qa='first_name']` | High |
| Last name | `input[data-qa='last_name']` | High |
| Address | `input[data-qa='address']` | High |
| Country | `select[data-qa='country']` | High |
| State | `input[data-qa='state']` | High |
| City | `input[data-qa='city']` | High |
| Zipcode | `input[data-qa='zipcode']` | High |
| Mobile number | `input[data-qa='mobile_number']` | High |
| Create account button | `button[data-qa='create-account']` | High |

## Confirmation Pages

| Element | Selector | Stability |
|---------|----------|-----------|
| Account created heading | `h2[data-qa='account-created']` | High |
| Continue button | `a[data-qa='continue-button']` | High |
| Account deleted heading | `h2[data-qa='account-deleted']` | High |

## Locator Rules

- Use `data-qa` attributes wherever available on Automation Exercise.
- No `Thread.sleep()`; use explicit waits from `WaitUtils`.
- Avoid absolute XPath and index-based selectors.
