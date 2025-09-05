document.addEventListener('DOMContentLoaded', () => {
    const queryForm = document.getElementById('query-form');
    const loadingIndicator = document.getElementById('loading-indicator');

    if (queryForm) {
        queryForm.addEventListener('submit', () => {
            if (loadingIndicator) {
                loadingIndicator.classList.remove('d-none');
            }
        });
    }

    const setupCopyButton = (buttonId, textContainerId) => {
        const copyButton = document.getElementById(buttonId);
        const textContainer = document.getElementById(textContainerId);

        if (copyButton && textContainer) {
            copyButton.addEventListener('click', () => {
                const textToCopy = textContainer.innerText;
                navigator.clipboard.writeText(textToCopy).then(() => {
                    const originalIcon = copyButton.innerHTML;
                    copyButton.innerHTML = '<i class="fas fa-check text-success"></i>';
                    setTimeout(() => {
                        copyButton.innerHTML = originalIcon;
                    }, 2000);
                }).catch(err => {
                    console.error('Failed to copy text: ', err);
                });
            });
        }
    };

    setupCopyButton('copy-sql-button', 'sql-query-text');
    setupCopyButton('copy-error-sql-button', 'sql-error-query-text');
});