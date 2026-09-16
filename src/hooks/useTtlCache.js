import { useState, useEffect } from 'react';

const DEFAULT_TTL = 60000; // 60 seconds
const cache = new Map();

export function useTtlCache(key, fetchFunction, ttl = DEFAULT_TTL) {
  const [data, setData] = useState(null);

  useEffect(() => {
    const now = Date.now();
    const cached = cache.get(key);

    if (cached && now < cached.expiresAt) {
      setData(cached.data);
    } else {
      fetchFunction().then(fetchedData => {
        const expiresAt = now + ttl;
        cache.set(key, { data: fetchedData, expiresAt });
        setData(fetchedData);
      });
    }
  }, [key, fetchFunction, ttl]);

  return data;
}
