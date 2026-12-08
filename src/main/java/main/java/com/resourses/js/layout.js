(function (global) {
    'use strict';

    var NAV_ID = 'siteNav';

    function filterSidebarMenu(query) {
        var nav = global.document.getElementById(NAV_ID);
        if (!nav) {
            return;
        }

        var q = (query || '').trim().toLowerCase();
        var items = nav.querySelectorAll('li.ui-menuitem');
        var i;

        for (i = 0; i < items.length; i++) {
            var item = items[i];
            var matches = !q || (item.textContent || '').toLowerCase().indexOf(q) !== -1;
            item.style.display = matches ? '' : 'none';
        }

        var submenus = nav.querySelectorAll('li.ui-menuitem-submenu');
        for (i = 0; i < submenus.length; i++) {
            var sub = submenus[i];
            var children = sub.querySelectorAll('li.ui-menuitem');
            var visible = false;
            var j;
            for (j = 0; j < children.length; j++) {
                if (children[j].offsetParent !== null) {
                    visible = true;
                    break;
                }
            }
            sub.style.display = visible ? '' : 'none';
        }
    }

    global.filterSidebarMenu = filterSidebarMenu;
})(window);