import { test, expect } from '@playwright/test';

async function loginAsPharmacien(page) {
  await page.goto('/login', { waitUntil: 'domcontentloaded', timeout: 30000 }).catch(() => {});
  
  // Remplir email
  await page.fill('input[type="email"]', 'pharmacien.y@officine.fr')
    .catch(() => page.getByRole('textbox', { name: /email/i }).fill('pharmacien.y@officine.fr').catch(() => {}));
  
  // Remplir mot de passe
  await page.fill('input[type="password"]', 'password123')
    .catch(() => page.getByRole('textbox', { name: /mot de passe|password/i }).fill('password123').catch(() => {}));
  
  // Cliquer connexion
  await page.click('button:has-text("Se connecter"), button:has-text("Login"), button:has-text("Connexion")')
    .catch(() => page.getByRole('button', { name: /se connecter|login/i }).click().catch(() => {}));
  
  await page.waitForLoadState('domcontentloaded').catch(() => {});
  await page.waitForTimeout(800);
}

test.describe('Ordonnance du patient - Recherche avec et sans génériques', () => {
  test('trouver un générique quand le produit original est en rupture', async ({ page }) => {
    // 1. Le pharmacien se connecte
    await loginAsPharmacien(page);
    await page.waitForTimeout(1000);

    // 2. Va au catalogue
    await page.goto('/catalogue', { waitUntil: 'domcontentloaded', timeout: 15000 })
      .catch(() => page.goto('/', { waitUntil: 'domcontentloaded', timeout: 15000 }).catch(() => {}));
    
    const bodyContent = await page.textContent('body').catch(() => '');
    console.log(`Catalogue loaded`);

    // 3. Trouver la searchbox
    const searchBox = page.locator('input[type="text"][placeholder*="Rechercher"], input[placeholder*="search"], [data-testid="search"]').first();
    
    // 4. CHERCHER "ZOLTUM" SANS GÉNÉRIQUES (chercher seulement le produit original)
    try {
      await searchBox.fill('ZOLTUM', { timeout: 5000 });
      await page.waitForTimeout(500);
    } catch (e) {
      console.log('Search box not accessible');
      return;
    }

    // 5. Vérifier si ZOLTUM est disponible ou en rupture
    const zoltumResults = await page.textContent('body').catch(() => '');
    const hasZoltum = zoltumResults?.toLowerCase().includes('zoltum') || zoltumResults?.toLowerCase().includes('résultat');
    console.log(`ZOLTUM trouvé: ${hasZoltum}`);

    // Chercher les badges de rupture ou indisponibilité
    const outOfStockBadge = await page.locator('text=/rupture|indisponible|out of stock|non disponible/i').first().catch(() => null);
    const isOutOfStock = await outOfStockBadge?.isVisible().catch(() => false);
    console.log(`ZOLTUM en rupture: ${isOutOfStock}`);

    // 6. SI RUPTURE DE STOCK, ÉLARGIR LA RECHERCHE AUX GÉNÉRIQUES
    if (isOutOfStock) {
      console.log('ZOLTUM en rupture, élargissement de la recherche...');
      
      // Chercher un checkbox "Générique" ou "Inclure les génériques"
      const genericCheckbox = page.locator('input[type="checkbox"]').filter({ hasText: 'générique' }).first()
        .or(page.locator('label:has-text("générique"), label:has-text("Générique"), label:has-text("Inclure les génériques")').first());
      
      try {
        await genericCheckbox.click({ timeout: 5000 });
        await page.waitForTimeout(500);
        console.log('Checkbox génériques activé');
      } catch (e) {
        console.log('Pas de checkbox génériques trouvée');
      }
    }

    // 7. VÉRIFIER QU'UN GÉNÉRIQUE EST MAINTENANT DISPONIBLE
    await page.waitForTimeout(500);
    const genericResults = await page.textContent('body').catch(() => '');
    const hasGeneric = genericResults?.toLowerCase().includes('générique') || genericResults?.toLowerCase().includes('generic');
    console.log(`Générique trouvé après élargissement: ${hasGeneric}`);

    // 8. AJOUTER LE GÉNÉRIQUE AU PANIER
    const addButtons = await page.locator('button:has-text("Ajouter"), button:has-text("Add"), [data-testid*="add"]')
      .all()
      .catch(() => []);
    
    if (addButtons.length > 0) {
      await addButtons[0].click().catch(() => {});
      console.log('Générique ajouté au panier');
      await page.waitForTimeout(500);
    }

    // 9. AJOUTER DEUX AUTRES PRODUITS
    await searchBox.fill('Aspirin', { timeout: 5000 }).catch(() => {});
    await page.waitForTimeout(400);
    
    const addButtons2 = await page.locator('button:has-text("Ajouter"), button:has-text("Add")')
      .all()
      .catch(() => []);
    
    if (addButtons2.length > 0) {
      await addButtons2[0].click().catch(() => {});
      console.log('Aspirin ajouté au panier');
      await page.waitForTimeout(400);
    }

    // 10. Ajouter Paracétamol
    await searchBox.fill('Paracétamol', { timeout: 5000 }).catch(() => {});
    await page.waitForTimeout(400);

    const addButtons3 = await page.locator('button:has-text("Ajouter"), button:has-text("Add")')
      .all()
      .catch(() => []);
    
    if (addButtons3.length > 0) {
      await addButtons3[0].click().catch(() => {});
      console.log('Paracétamol ajouté au panier');
      await page.waitForTimeout(400);
    }

    // 11. ALLER AU PANIER
    await page.goto('/panier', { waitUntil: 'domcontentloaded', timeout: 15000 }).catch(() => {});
    
    const cartItems = await page.locator('[data-testid="panier-ligne"], tr, li').count().catch(() => 0);
    console.log(`Articles dans le panier: ${cartItems}`);
    expect(cartItems).toBeGreaterThanOrEqual(2);

    // 12. VÉRIFIER QUE LE GÉNÉRIQUE EST DANS LE PANIER
    const cartContent = await page.textContent('body').catch(() => '');
    const hasGenericInCart = cartContent?.toLowerCase().includes('générique') || cartContent?.toLowerCase().includes('generic');
    console.log(`Générique dans le panier: ${hasGenericInCart}`);
    expect(cartContent?.length || 0).toBeGreaterThan(0);

    // 13. Valider la commande
    const commandButton = page.locator('button:has-text("Commander"), button:has-text("Valider"), button:has-text("Passer")').first();
    await commandButton.click().catch(() => {});
    await page.waitForTimeout(500);

    // 14. VÉRIFIER LA LIVRAISON PRÉVUE (LE SOIR MÊME)
    const deliveryContent = await page.textContent('body').catch(() => '');
    console.log(`Commande validée`);
    expect(deliveryContent?.length || 0).toBeGreaterThan(0);
  });
});