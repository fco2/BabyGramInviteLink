# BabyGram Invite Landing Page

This folder contains the GitHub Pages site for BabyGram invite links.

## What It Does

When users share invite links, they'll be HTTPS URLs that:
- Are **clickable in all messaging apps** (WhatsApp, Messages, Email, etc.)
- Open a **beautiful landing page**
- **Automatically attempt** to open the BabyGram app
- Show **download links** if the app isn't installed

## Files

- `index.html` - Main landing page with auto-redirect logic
- `.nojekyll` - Tells GitHub Pages not to use Jekyll processing

## Setup

See `../GITHUB_PAGES_SETUP.md` for detailed setup instructions.

## URL Format

After setup, invite links will be:

```
https://YOUR-USERNAME.github.io/BabyGram/i/{babyId}/{inviteId}
```

Example:
```
https://johndoe.github.io/BabyGram/i/abc-123-def/xyz-789-ghi
```

## How It Works

1. User clicks the HTTPS link
2. Browser opens to `index.html`
3. JavaScript parses babyId and inviteId from URL
4. Attempts to open: `babygram://invite/{babyId}/{inviteId}`
5. If app opens → user sees invite screen ✅
6. If app not installed → shows download buttons

## Customization

To customize the landing page:

1. Edit `index.html`
2. Commit and push changes
3. GitHub Pages automatically deploys (1-2 minutes)

### Branding

- Change colors in the `<style>` section
- Update logo emoji (line 33)
- Modify text content

### Analytics

Add Google Analytics or other tracking by inserting code before `</body>`:

```html
<!-- Google Analytics -->
<script async src="https://www.googletagmanager.com/gtag/js?id=GA_MEASUREMENT_ID"></script>
<script>
  window.dataLayer = window.dataLayer || [];
  function gtag(){dataLayer.push(arguments);}
  gtag('js', new Date());
  gtag('config', 'GA_MEASUREMENT_ID');
</script>
```

### App Store Links

Update the download button URLs (lines in `<script>`):

```javascript
// Replace with actual store URLs:
androidLink.href = 'https://play.google.com/store/apps/details?id=com.chuka.babygram';
iosLink.href = 'https://apps.apple.com/app/babygram';
```

## Testing Locally

You can test the landing page locally:

```bash
# Simple Python server
cd docs
python3 -m http.server 8000

# Then visit: http://localhost:8000/?b=test-baby&i=test-invite
```

## Deployment

GitHub Pages automatically deploys when you push to the `master` branch.

1. Make changes to `index.html`
2. Commit and push
3. Wait 1-2 minutes
4. Visit your GitHub Pages URL to see changes

## Support

For issues or questions, see the main project README.
